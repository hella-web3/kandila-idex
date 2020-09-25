package app.kandila.idex.config;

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
    private static final String IDEX_WSS_BASE_URL = "wss://websocket-sandbox.idex.io/v1/";

    private static final String TEST_URL = "ws://localhost:8890/";

    private final URI idexWssBaseUri = URI.create(IDEX_WSS_BASE_URL);

    @Bean
    Jackson2JsonDecoder jackson2JsonDecoder() {
        Jackson2JsonDecoder jackson2JsonDecoder = new Jackson2JsonDecoder();

        return jackson2JsonDecoder;
    }

    @Bean
    Mono<RSocketRequester> rSocketRequester(Jackson2JsonDecoder jackson2JsonDecoder) {

        return RSocketRequester.builder()
                .dataMimeType(MimeTypeUtils.APPLICATION_JSON)
                .rsocketStrategies(RSocketStrategies.builder().decoders(decoders -> decoders.add(jackson2JsonDecoder)).build())
                .connectWebSocket(URI.create(TEST_URL));
    }
}
