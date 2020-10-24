package app.kandila.idex.service.compound;

import app.kandila.idex.model.compound.Ctoken;
import app.kandila.idex.model.compound.CtokenResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Service
public class CompoundHttpServiceImpl {

    private static final Logger logger = LoggerFactory.getLogger(CompoundHttpServiceImpl.class);

    @Autowired
    WebClient compoundWebClient;

    public Mono<CtokenResponse> ctokens() {

        logger.info(compoundWebClient.toString());

        return compoundWebClient.get()
                .uri("/v2/ctoken")
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(CtokenResponse.class));
    }
}
