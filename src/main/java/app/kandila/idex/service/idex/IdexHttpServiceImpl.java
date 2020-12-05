package app.kandila.idex.service.idex;

import app.kandila.idex.model.idex.rest.Asset;
import app.kandila.idex.model.idex.rest.CandlesResponse;
import app.kandila.idex.model.idex.rest.Exchange;
import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.model.idex.rest.Ticker;
import app.kandila.idex.model.idex.rest.Time;
import app.kandila.idex.model.idex.rest.Trade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import static org.springframework.http.HttpMethod.GET;

@Service
public class IdexHttpServiceImpl {
    @Autowired
    WebClient idexWebClient;

    public Mono<String> ping() {
        return idexWebClient.get()
                .uri("/v1/ping")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(String.class));
    }

    public Mono<Time> time() {
        return idexWebClient.get()
                .uri("/v1/time")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(Time.class));
    }

    public Mono<List<Asset>> assets() {
        return idexWebClient.get()
                .uri("/v1/assets")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(new ParameterizedTypeReference<List<Asset>>() {
                }));
    }

    public Mono<Exchange> exchange() {
        return idexWebClient.get()
                .uri("/v1/exchange")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(Exchange.class));
    }

    public Mono<List<CandlesResponse>> candles(String market) {

        return idexWebClient.method(GET)
                .uri("/v1/candles?market={market}&interval=1d&limit=15", market)
                .exchange()
                .flatMap(clientResponse -> clientResponse
                        .bodyToMono(new ParameterizedTypeReference<List<CandlesResponse>>() {
                        }));
    }

    public Mono<List<Ticker>> tickers(String market) {
        return idexWebClient.get()
                .uri("/v1/tickers?market={market}", market)
                .exchange()
                .flatMap(clientResponse -> clientResponse
                        .bodyToMono(new ParameterizedTypeReference<List<Ticker>>() {
                        })).log();
    }

    public Mono<List<Market>> allMarkets() {
        return idexWebClient.get()
                .uri("/v1/markets")
                .exchange()
                .flatMap(clientResponse -> clientResponse
                        .bodyToMono(new ParameterizedTypeReference<List<Market>>() {
                        }));
    }

    public Flux<Market> marketsFlux() {
        return idexWebClient.get()
                .uri("/v1/markets")
                .retrieve()
                .bodyToFlux(Market.class);
    }

    public Mono<List<Trade>> allTrades(String market) {
        return idexWebClient.get()
                .uri("/v1/trades?market={market}&limit=5", market)
                .exchange()
                .flatMap(clientResponse -> clientResponse
                        .bodyToMono(new ParameterizedTypeReference<List<Trade>>() {
                        }));
    }
}
