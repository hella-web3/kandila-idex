package app.kandila.idex.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import java.net.URI;

@Configuration
public class WebClientConfig {
    private static final String IDEX_HTTPS_V2_BASE_URL = "https://api-sandbox.idex.io/";

    private static final String LOOPRING_HTTPS_V2_BASE_URL = "https://api.loopring.io/api";

    private static final String COMPOUND_HTTPS_V2_BASE_URL = "https://api.compound.finance/api";

    @Bean
    public WebClient idexWebClient() {

        return WebClient.create(IDEX_HTTPS_V2_BASE_URL);
    }

    @Bean
    public WebClient loopringWebClient() {

        return WebClient.create(LOOPRING_HTTPS_V2_BASE_URL);
    }

    @Bean
    public WebClient compoundWebClient() {

        return WebClient.create(COMPOUND_HTTPS_V2_BASE_URL);
    }
}
