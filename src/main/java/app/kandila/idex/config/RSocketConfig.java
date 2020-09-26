package app.kandila.idex.config;

import io.rsocket.RSocket;
import io.rsocket.SocketAcceptor;
import io.rsocket.core.RSocketConnector;
import io.rsocket.frame.decoder.PayloadDecoder;
import io.rsocket.metadata.WellKnownMimeType;
import io.rsocket.transport.netty.client.WebsocketClientTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.messaging.rsocket.RSocketStrategies;
import org.springframework.messaging.rsocket.annotation.support.RSocketMessageHandler;
import org.springframework.security.rsocket.metadata.SimpleAuthenticationEncoder;
import org.springframework.security.rsocket.metadata.UsernamePasswordMetadata;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import reactor.core.publisher.Mono;

import java.net.URI;

@Configuration
public class RSocketConfig {
    private static final String IDEX_WSS_V2_BASE_URL = "wss://websocket-sandbox.idex.io/v1/";

    private static final String COINBASE_PRO_BASE_URL = "wss://ws-feed-public.sandbox.pro.coinbase.com";

    private static final String IDEX_WSS_V1 = "wss://datastream.idex.market";

    private static final String TEST_URL = "ws://localhost:8890/";

    private static final MimeType SIMPLE_AUTH = MimeTypeUtils
            .parseMimeType(WellKnownMimeType.MESSAGE_RSOCKET_AUTHENTICATION.getString());

    private final URI idexWssBaseUri = URI.create(IDEX_WSS_V2_BASE_URL);

    private final URI coinbaseProWssBaseUri = URI.create(COINBASE_PRO_BASE_URL);

    @Bean
    Jackson2JsonDecoder jackson2JsonDecoder() {
        Jackson2JsonDecoder jackson2JsonDecoder = new Jackson2JsonDecoder();

        return jackson2JsonDecoder;
    }

    @Bean
    Jackson2JsonEncoder jackson2JsonEncoder() {
        Jackson2JsonEncoder jackson2JsonEncoder = new Jackson2JsonEncoder();

        return jackson2JsonEncoder;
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
    Mono<RSocket> rSocket() {

        return RSocketConnector.create()
                .payloadDecoder(PayloadDecoder.ZERO_COPY)
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON.getType())
                .connect(WebsocketClientTransport.create(idexWssBaseUri));
    }

    @Bean
    Mono<RSocketRequester> rSocketCoinbasePro(Jackson2JsonDecoder jackson2JsonDecoder,
                                              Jackson2JsonEncoder jackson2JsonEncoder) {

        UsernamePasswordMetadata user = new UsernamePasswordMetadata("test", "test");



        return RSocketRequester.builder()
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON)
                .setupMetadata(user, SIMPLE_AUTH)
                .rsocketStrategies(RSocketStrategies.builder()
                        .decoders(decoders -> decoders.add(jackson2JsonDecoder))
                        .encoders(encoders -> encoders.add(jackson2JsonEncoder))
                        .encoders(encoders -> encoders.add(new SimpleAuthenticationEncoder()))
                        .build())
                .connectWebSocket(coinbaseProWssBaseUri);
    }
}
