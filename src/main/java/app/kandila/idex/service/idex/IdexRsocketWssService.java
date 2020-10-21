package app.kandila.idex.service.idex;

import io.rsocket.Payload;
import reactor.core.publisher.Flux;

public interface IdexRsocketWssService {

    /**
     * Subscribe to ticker
     * <p>
     * Example:
     * wss://websocket.idex.io/v1/ETH-USDC@ticker
     *
     * @see <a href="https://docs.idex.io/?shell#tickers">Subscribe to Ticker</a>
     * @return
     */
    Flux<Payload> subscribeTickerV2(String market);

    Flux<Payload> subscribeTicker(String market);
}
