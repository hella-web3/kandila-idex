package app.kandila.idex.service.loopring;

import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.model.loopring.LoopringMarketData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class LoopringHttpServiceImpl {

    @Autowired
    WebClient loopringWebClient;

    public Mono<LoopringMarket> markets() {

        System.out.println("loopringWebClient = " + loopringWebClient);

        return loopringWebClient.get()
                .uri("/v2/exchange/markets")
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringMarket.class));
    }
}
