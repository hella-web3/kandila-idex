package app.kandila.idex.service.loopring;

import app.kandila.idex.model.loopring.LoopringExchange;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.model.loopring.LoopringResultInfo;
import app.kandila.idex.model.loopring.LoopringTicker;
import app.kandila.idex.model.loopring.LoopringTickerData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class LoopringHttpServiceImpl {
    @Autowired
    WebClient loopringWebClient;

    public Mono<LoopringMarket> markets() {

        return loopringWebClient.get()
                .uri("/v2/exchange/markets")
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringMarket.class));
    }

    public Mono<LoopringExchange> exchange() {

        return loopringWebClient.get()
                .uri("/v2/exchange/info")
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringExchange.class));
    }

    public Mono<LoopringTicker> tickers(String market) {

        return loopringWebClient.get()
                .uri("/v2/ticker?market={market}", market)
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringTickerRaw.class))
                .flatMap(loopringTickerRaw -> {

                    final var loopringTicker = new LoopringTicker()
                            .setResultInfo(loopringTickerRaw.resultInfo);

                    loopringTicker.setData(loopringTickerRaw.data.stream()
                            .map(ticker -> {
                                final LoopringTickerData loopringTickerData = new LoopringTickerData();

                                loopringTickerData.setTradingPairId(ticker.get(0));
                                loopringTickerData.setUpdateTimestamp(ticker.get(1));
                                loopringTickerData.setBasetokenVolume(ticker.get(2));
                                loopringTickerData.setQuoteTokenVolume(ticker.get(3));
                                loopringTickerData.setOpenPrice(ticker.get(4));
                                loopringTickerData.setHighestPrice(ticker.get(5));
                                loopringTickerData.setLowestPrice(ticker.get(6));
                                loopringTickerData.setClosingPrice(ticker.get(7));
                                loopringTickerData.setNumberOfTrades(ticker.get(8));
                                loopringTickerData.setHighestBidPrice(ticker.get(9));
                                loopringTickerData.setLowestAskPrice(ticker.get(10));

                                return loopringTickerData;
                            }).collect(toList()));


                    return Mono.just(loopringTicker);
                });
    }

    private static class LoopringTickerRaw {
        private LoopringResultInfo resultInfo;

        private List<List<String>> data;

        public LoopringResultInfo getResultInfo() {
            return resultInfo;
        }

        public LoopringTickerRaw setResultInfo(LoopringResultInfo resultInfo) {
            this.resultInfo = resultInfo;
            return this;
        }

        public List<List<String>> getData() {
            return data;
        }

        public LoopringTickerRaw setData(List<List<String>> data) {
            this.data = data;
            return this;
        }
    }
}
