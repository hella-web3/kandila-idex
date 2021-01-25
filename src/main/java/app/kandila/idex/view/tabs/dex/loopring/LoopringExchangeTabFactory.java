package app.kandila.idex.view.tabs.dex.loopring;

import app.kandila.idex.model.loopring.LoopringCandle;
import app.kandila.idex.model.loopring.LoopringCandleData;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.model.loopring.LoopringMarketData;
import app.kandila.idex.model.loopring.LoopringTrade;
import app.kandila.idex.model.loopring.LoopringTradeData;
import app.kandila.idex.service.loopring.LoopringHttpServiceImpl;
import app.kandila.idex.view.div.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.dex.ExchangeInfoDetails;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import app.kandila.idex.view.tabs.dex.ExchangeTabFactory;
import app.kandila.idex.view.tabs.dex.MainTabSection;
import app.kandila.idex.view.tabs.dex.SideTabSection;
import com.github.appreciated.apexcharts.helper.Coordinate;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import static app.kandila.idex.view.tabs.dex.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.dex.ExchangeTabFactory.getDelta;
import static app.kandila.idex.view.tabs.dex.MainTabSection.setSpinner;
import static java.util.stream.Collectors.toCollection;

@SpringComponent
public class LoopringExchangeTabFactory implements ExchangeTabFactory<LoopringMarket, LoopringCandleData> {

    static Logger log = Logger.getLogger(LoopringExchangeTabFactory.class.getName());

    public static final String HTTPS_LOOPRING_IO = "https://loopring.io/";

    private final SideTabSection sideTabSection = LoopringSideTabSection.create();

    @Autowired
    LoopringHttpServiceImpl loopringHttpService;

    private final MainTabSection mainTabSection = MainTabSection.builder()
            .marketsComboBoxValueChangeFunction(this::getCandlesAndBuildChart)
            .addPriceBlockFunction(this::addPriceBlock)
            .marketsComboBoxLabel("Loopring Market Graphs")
            .signUpUrl("https://loopring.io/invite/6786")
            .feeScheduleUrl("https://loopring.io/document/fees")
            .faqUrl("https://medium.com/loopring-protocol/loopring-exchange-faq-196d6c40f6cf")
            .ethContractUrl("https://etherscan.io/address/loopringio.eth")
            .newsUrl("https://cryptopanic.com/news?search=loopring%20exchange")
            .create();

    private BiConsumer<MainTabSection, LoopringMarket> populateMarketsComboBoxFunction;

    private ExchangeTab<LoopringMarket> exchangeTab;

    @Override
    public ExchangeTab<LoopringMarket> create() {
        exchangeTab = ExchangeTab
                .create(mainTabSection, sideTabSection, populateMarketsComboBoxFunction, loopringHttpService.markets());

        exchangeTab.setMarketsDropdownFunction();
        return exchangeTab;
    }

    @Override
    public void afterPropertiesSet() {

        populateMarketsComboBoxFunction = (mainTabSectionVal, loopringMarket) ->
                mainTabSectionVal.populateMarketDataComboBoxes(loopringMarket.getData()
                        .stream()
                        .map(LoopringMarketData::getMarket)
                        .collect(toCollection(TreeSet::new)));

        showExchangeInfo();
    }

    @Override
    public void showExchangeInfo() {
        loopringHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfoDetails = ExchangeInfoDetails.create()
                            .home(HTTPS_LOOPRING_IO)
                            .address(exchange.getData().getExchangeAddress());

                    sideTabSection.getInfoLayout().add(exchangeInfoDetails);
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();
    }

    private void addPriceBlock(VaadinService vaadinService, UI currentUI,
                               VaadinSession vaadinSession, String basePair) {

        final Icon spinner = setSpinner(currentUI, mainTabSection);
        mainTabSection.clearDisplayArea();

        loopringHttpService.markets()
                .delaySubscription(Duration.ofMillis(100))
                .subscribe(marketObject -> {

                    final var marketParam = marketObject.getData()
                            .stream()
                            .filter(filterMarketPairStrings(basePair))
                            .map(LoopringMarketData::getMarket)
                            .collect(Collectors.joining(","));

                    loopringHttpService.tickers(marketParam)
                            .doOnError(error -> {
                                log.info(marketParam);
                                log.info(error.getMessage());
                            })
                            .doOnSuccess(loopringTicker -> {
                                UI.setCurrent(currentUI);
                                VaadinService.setCurrent(vaadinService);

                                loopringTicker.getData().stream()
/*                                        .filter(ticker -> !ticker.getOpenPrice().isEmpty()
                                                && !ticker.getClosingPrice().isEmpty())*/
                                        .forEach(ticker ->
                                                currentUI.access(() -> {

                                                    final Mono<List<LoopringTradeData>> tradesFlux = loopringHttpService.trades(ticker.getTradingPairId())
                                                            .map(LoopringTrade::getData);

                                                    final Function<List<LoopringTradeData>, String[]> extractTimesFunction = tradesList -> tradesList.stream()
                                                            .map(LoopringTradeData::getTradeTime)
                                                            .map(time -> Instant.ofEpochMilli(time).toString())
                                                            .toArray(String[]::new);

                                                    final Function<List<LoopringTradeData>, String[]> extractPriceSeriesFunction = tradesList -> tradesList.stream()
                                                            .map(LoopringTradeData::getPrice)
                                                            .toArray(String[]::new);

                                                    final PriceBlock.PriceBlockBuilder<LoopringTrade> priceBlock = PriceBlock
                                                            .builder(currentUI, ticker.getOpenPrice(), ticker.getClosingPrice())
                                                            .setLabel(ticker.getTradingPairId())
                                                            .setPrice(ticker.getClosingPrice())
                                                            .setDelta(getDelta(ticker.getOpenPrice(), ticker.getClosingPrice()))
                                                            .setLow(ticker.getLowestPrice())
                                                            .setHigh(ticker.getHighestPrice())
                                                            .setCurrentUI(currentUI)
                                                            .setVaadinService(vaadinService)
                                                            .setTradesFlux(tradesFlux)
                                                            .setExtractTimesFunction(extractTimesFunction)
                                                            .setExtractPriceSeriesFunction(extractPriceSeriesFunction);

                                                    currentUI.getPage().retrieveExtendedClientDetails(extendedClientDetails -> {
                                                        DateTimeFormatter formatter =
                                                                DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                                                                        .withLocale(vaadinSession.getLocale())
                                                                        .withZone(ZoneId.of(extendedClientDetails.getTimeZoneId()));

                                                        priceBlock.setTime(formatter.format(Instant.ofEpochMilli((ticker.getUpdateTimestamp()))));
                                                    });

                                                    mainTabSection.removeFromTicker(spinner);
                                                    mainTabSection.addToTicker(priceBlock.build());
                                                    currentUI.push();
                                                })
                                        );
                            }).log().subscribe();
                });
    }

    private Predicate<LoopringMarketData> filterMarketPairStrings(String basePair) {
        return market -> market.getMarket().contains("-")
                && market.getMarket().split("-")[0].equalsIgnoreCase(basePair);
    }

    @Override
    public Series<Coordinate> convertCandlesDataToSeriesData(LoopringCandleData candlesResponse) {
        return new Series<>(new Coordinate<>(getISOString(Long.parseLong(candlesResponse.getStartTime())),
                new BigDecimal(candlesResponse.getOpeningPrice()), new BigDecimal(candlesResponse.getHighestPrice()),
                new BigDecimal(candlesResponse.getLowestPrice()), new BigDecimal(candlesResponse.getClosingPrice())));
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI,
                                         VaadinSession vaadinSession, String market) {

        buildCandleStickChart(loopringHttpService.candles(market)
                        .map(LoopringCandle::getData),
                vaadinService,
                currentUI,
                market,
                mainTabSection);
    }
}
