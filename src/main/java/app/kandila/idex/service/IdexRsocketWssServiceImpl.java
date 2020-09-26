package app.kandila.idex.service;

import app.kandila.idex.IdexApplication;
import io.rsocket.Payload;
import io.rsocket.RSocket;
import io.rsocket.util.EmptyPayload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static java.lang.String.format;

@Service
public class IdexRsocketWssServiceImpl implements IdexRsocketWssService {
    private static final Logger logger = LoggerFactory.getLogger(IdexRsocketWssServiceImpl.class);

    private static final String RINKEBY_WALLET = "0x8E61a42daBda412BE211fAa16D9414506935C9CC";

    @Autowired
    Mono<RSocket> rSocketMono;

    public static Flux<Payload> makeRequestV2(RSocket rSocket, String market) {

        System.out.println("IdexServiceImpl.makeRequestV2");
        System.out.println("availability = " + rSocket.availability());
        System.out.println("rSocket = " + rSocket.toString());
        System.out.println("class = " + rSocket.getClass());
        System.out.println(format("%s-CUR@ticker", market));

        return rSocket
                .requestStream(EmptyPayload.INSTANCE)
                .doOnSubscribe(subscription -> subscription.request(1))
                .doOnEach(payloadSignal -> {
                    logger.info("payload signal: " + payloadSignal.toString());
                    logger.info("Type: " + payloadSignal.getType().toString());
                    logger.info("Error msg: " + payloadSignal.getThrowable());
                }).doOnError(error -> logger.error("On Error: " + error.getMessage()))
                .log();
    }

    private static Flux<Payload> makeRequest(RSocket rSocket, String market) {

        return rSocket
                .requestStream(EmptyPayload.INSTANCE)
                .doOnSubscribe(subscription -> subscription.request(1))
                .doOnEach(payloadSignal -> {
                    logger.info(payloadSignal.get().getDataUtf8());
                }).doOnError(error -> logger.error(error.getMessage()))
                .log();
    }

    @Override
    public Flux<Payload> subscribeTickerV2(String market) {

        return rSocketMono
                .flux()
                .flatMap(requester -> makeRequestV2(requester, market));
    }

    @Override
    public Flux<Payload> subscribeTicker(String market) {

        return rSocketMono
                .flux()
                .flatMap(requester -> makeRequest(requester, market));
    }
}
