package app.kandila.idex;

import app.kandila.idex.model.Ticker;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class IdexServiceImpl implements IdexService {
    private static final Logger logger = LoggerFactory.getLogger(IdexApplication.class);

    private static final String RINKEBY_WALLET = "0x8E61a42daBda412BE211fAa16D9414506935C9CC";

    @Autowired
    Mono<RSocketRequester> rSocketRequesterMono;

    private static Flux<Ticker> apply(RSocketRequester rSocketRequester) {
        return rSocketRequester
                .route("ETH-USDC@ticker")
                .retrieveFlux(Ticker.class).log();
    }

    @Override
    public Flux<Ticker> subscribeTicker() {

        return rSocketRequesterMono
                .flux()
                .flatMap(IdexServiceImpl::apply);
    }
}
