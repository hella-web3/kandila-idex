package app.kandila.idex.config;

import io.rsocket.Payload;
import io.rsocket.RSocket;
import io.rsocket.core.RSocketConnector;
import io.rsocket.frame.decoder.PayloadDecoder;
import io.rsocket.transport.netty.client.WebsocketClientTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.messaging.rsocket.RSocketStrategies;
import org.springframework.util.MimeTypeUtils;
import reactor.core.publisher.Mono;

import java.net.URI;

@Configuration
public class RSocketConfig {
    private static final String IDEX_WSS_V2_BASE_URL = "wss://websocket-sandbox.idex.io/v1/";

    private static final String IDEX_WSS_V1 = "wss://datastream.idex.market";

    private static final String TEST_URL = "ws://localhost:8890/";

    private final URI idexWssBaseUri = URI.create(IDEX_WSS_V2_BASE_URL);

    @Bean
    Jackson2JsonDecoder jackson2JsonDecoder() {
        Jackson2JsonDecoder jackson2JsonDecoder = new Jackson2JsonDecoder();

        return jackson2JsonDecoder;
    }

/*    @Bean
    Mono<RSocketRequester> rSocketRequester(Jackson2JsonDecoder jackson2JsonDecoder) {

        // Thin wrapper around RSocket
        return RSocketRequester.builder()
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON)
                .rsocketStrategies(RSocketStrategies.builder()
                        .decoders(decoders -> decoders.add(jackson2JsonDecoder)).build())
                .connectWebSocket(idexWssBaseUri);
    }*/

    @Bean
    Mono<RSocket> rSocket(Jackson2JsonDecoder jackson2JsonDecoder) {

        return RSocketConnector.create()
                .payloadDecoder(PayloadDecoder.ZERO_COPY)
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON.getType())
                .connect(WebsocketClientTransport.create(idexWssBaseUri));
    }
}
