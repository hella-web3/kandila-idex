package app.kandila.idex.service.cbpro;

import app.kandila.idex.model.cbpro.Channel;
import app.kandila.idex.model.cbpro.Request;
import app.kandila.idex.model.cbpro.WebsocketError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import static java.lang.String.format;

@Service
public class CoinbaseProRSocketWssServiceImpl {
    private static final Logger logger = LoggerFactory.getLogger(CoinbaseProRSocketWssServiceImpl.class);

    @Autowired
    Mono<RSocketRequester> rSocketCoinbasePro;

    public static Mono<WebsocketError> makeHeartbeatRequest(RSocketRequester rSocket, String market) {

        System.out.println("CoinbaseProRSocketWssServiceImpl.makeHeartbeatRequest");
        System.out.println("rSocket = " + rSocket.toString());
        System.out.println("class = " + rSocket.getClass());
        System.out.println(format("%s-CUR@ticker", market));

        return rSocket
                .route("")
                .data(createHeartBeatRequest())
                .retrieveMono(WebsocketError.class)
                .doOnSubscribe(subscription -> logger.info("Subscribe to Rsocket CB Heartbeat: " + subscription.toString()))
                .doOnEach(payloadSignal -> {
                    System.out.println("CoinbaseProRSocketWssServiceImpl.makeHeartbeatRequest");
                    logger.info("payload signal: " + payloadSignal.toString());
                    logger.info("Type: " + payloadSignal.getType().toString());
                    logger.info("String: " + payloadSignal.get());
                }).doOnError(error -> logger.error("On Error: " + error.getMessage()))
                .log();
    }

    private static Mono<Request> createHeartBeatRequest() {
        return Mono.just(new Request()
                .setType("subscribe")
                .setChannels(new Channel[]{new Channel()
                        .setName("")
                        .setProductIds(new String[]{"ETH-EUR"})}));
    }

    public Mono<WebsocketError> subscribeHeartbeat(String market) {

        System.out.println("CoinbaseProRSocketWssServiceImpl.subscribeTickerV2");
        return rSocketCoinbasePro
                .doOnSubscribe(subscription -> logger.info("subscribed to RSocket: " + subscription))
                .doOnNext(next -> logger.info("value: " + next.toString()))
                .doOnError(err -> logger.error("Error connecting to websocket: " + err.getMessage()))
                .flatMap(requester -> makeHeartbeatRequest(requester, market))
                .log();
    }
}
