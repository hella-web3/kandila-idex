package app.kandila.idex.config;

import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    private static final String IDEX_HTTPS_V2_BASE_URL = "https://api-sandbox.idex.io/";

    private static final String LOOPRING_HTTPS_V2_BASE_URL = "https://api.loopring.io/api";

    private static final String COMPOUND_HTTPS_V2_BASE_URL = "https://api.compound.finance/api";

    @Value("${spring.devtools.app.kandila.idex.a}")
    private String idexA;

    @Value("${spring.devtools.app.kandila.idex.s}")
    private String idexS;

    @Value("${spring.devtools.app.kandila.loopring.a}")
    private String loopringA;

    @Bean
    public WebClient idexWebClient() {

        return WebClient.builder().baseUrl(IDEX_HTTPS_V2_BASE_URL).defaultHeaders(httpHeaders -> {
            httpHeaders.set("IDEX-API-Key", idexA);
            httpHeaders.set("IDEX-HMAC-Signature", new HmacUtils(HmacAlgorithms.HMAC_SHA_512, idexS.getBytes()).hmacHex(idexS.getBytes()));
        }).build();
    }

    @Bean
    public WebClient loopringWebClient() {
        return WebClient.builder().baseUrl(LOOPRING_HTTPS_V2_BASE_URL).defaultHeaders(httpHeaders -> {
            httpHeaders.set("X-API-SIG", loopringA);
        }).build();
    }

    @Bean
    public WebClient compoundWebClient() {

        return WebClient.create(COMPOUND_HTTPS_V2_BASE_URL);
    }
}
