package app.kandila.idex;

import app.kandila.idex.model.Ticker;
import reactor.core.publisher.Flux;

public interface IdexService {
    /**
     * Get auth token /v1/wsToken.
     * <p>
     * Example:
     * wss://websocket.idex.io/v1/ETH-USDC@ticker
     *
     * @see <a href="https://docs.idex.io/?shell#tickers">Subscribe to Ticker</a>
     * @return
     */
    Flux<Ticker> subscribeTicker();
}
