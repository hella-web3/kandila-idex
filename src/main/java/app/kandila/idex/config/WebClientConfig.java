package app.kandila.idex.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import java.net.URI;

@Configuration
public class WebClientConfig {
    private static final String IDEX_HTTPS_V2_BASE_URL = "https://api-sandbox.idex.io/";

    private final URI idexWssBaseUri = URI.create(IDEX_HTTPS_V2_BASE_URL);

    @Bean
    public WebClient webClient() {

        return WebClient.create(IDEX_HTTPS_V2_BASE_URL);
    }
}
