package app.kandila.idex.service.loopring;

import app.kandila.idex.model.loopring.LoopringCandle;
import app.kandila.idex.model.loopring.LoopringCandleData;
import app.kandila.idex.model.loopring.LoopringExchange;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.model.loopring.LoopringResultInfo;
import app.kandila.idex.model.loopring.LoopringTicker;
import app.kandila.idex.model.loopring.LoopringTickerData;
import app.kandila.idex.model.loopring.LoopringTrade;
import app.kandila.idex.model.loopring.LoopringTradeData;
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

    private static LoopringTickerData serializeTickerRawData(List<String> ticker) {

        return new LoopringTickerData()
                .setTradingPairId(ticker.get(0))
                .setUpdateTimestamp(Long.parseLong(ticker.get(1)))
                .setBasetokenVolume(ticker.get(2))
                .setQuoteTokenVolume(ticker.get(3))
                .setOpenPrice(ticker.get(4))
                .setHighestPrice(ticker.get(5))
                .setLowestPrice(ticker.get(6))
                .setClosingPrice(ticker.get(7))
                .setNumberOfTrades(ticker.get(8))
                .setHighestBidPrice(ticker.get(9))
                .setLowestAskPrice(ticker.get(10));
    }

    private static LoopringCandleData serializeCandleRawData(List<String> ticker) {
        return new LoopringCandleData()
                .setStartTime(ticker.get(0))
                .setNumberOfTransactions(ticker.get(1))
                .setOpeningPrice(ticker.get(2))
                .setClosingPrice(ticker.get(3))
                .setHighestPrice(ticker.get(4))
                .setLowestPrice(ticker.get(5))
                .setTotalTransactionVolumeBaseToken(ticker.get(6))
                .setTotalTransactionVolumeQuoteToken(ticker.get(7));
    }

    private static LoopringTradeData serializeTradeRawData(List<String> trade) {
        return new LoopringTradeData()
                .setTradeTime(Long.parseLong(trade.get(0)))
                .setRecordId(trade.get(1))
                .setBuyOrSell(trade.get(2))
                .setVolume(trade.get(3))
                .setPrice(trade.get(4))
                .setMarket(trade.get(5))
                .setFees(trade.get(6));
    }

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
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringRawData.class))
                .flatMap(loopringRawData ->
                        Mono.just(new LoopringTicker()
                                .setResultInfo(loopringRawData.resultInfo)
                                .setData(loopringRawData.data.stream()
                                        .map(LoopringHttpServiceImpl::serializeTickerRawData)
                                        .collect(toList())))
                );
    }

    public Mono<LoopringCandle> candles(String market) {

        return loopringWebClient.get()
                .uri("/v2/candlestick?market={market}&interval=1d&limit=15", market)
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringRawData.class))
                .flatMap(loopringRawData ->

                        Mono.just(new LoopringCandle()
                                .setResultInfo(loopringRawData.resultInfo)
                                .setData(loopringRawData.data.stream()
                                        .map(LoopringHttpServiceImpl::serializeCandleRawData)
                                        .collect(toList())))
                );
    }

    public Mono<LoopringTrade> trades(String market) {

        return loopringWebClient.get()
                .uri("/v2/trade?market={market}", market)
                .exchange()
                .log()
                .flatMap(clientResponse -> clientResponse.bodyToMono(LoopringRawData.class))
                .flatMap(loopringRawData ->
                        Mono.just(new LoopringTrade()
                                .setResultInfo(loopringRawData.resultInfo)
                                .setData(loopringRawData.data.stream()
                                        .map(LoopringHttpServiceImpl::serializeTradeRawData)
                                        .collect(toList())))
                );
    }

    private static class LoopringRawData {
        private LoopringResultInfo resultInfo;

        private List<List<String>> data;

        public LoopringResultInfo getResultInfo() {
            return resultInfo;
        }

        public LoopringRawData setResultInfo(LoopringResultInfo resultInfo) {
            this.resultInfo = resultInfo;
            return this;
        }

        public List<List<String>> getData() {
            return data;
        }

        public LoopringRawData setData(List<List<String>> data) {
            this.data = data;
            return this;
        }
    }
}
