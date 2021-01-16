package app.kandila.idex.view.tabs.dex.idex;

import app.kandila.idex.model.idex.rest.CandlesResponse;
import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.model.idex.rest.Trade;
import app.kandila.idex.service.idex.IdexHttpServiceImpl;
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

import static app.kandila.idex.view.tabs.dex.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.dex.MainTabSection.setSpinner;
import static java.util.stream.Collectors.toCollection;

@SpringComponent
public class IdexExchangeTabFactory implements ExchangeTabFactory<List<Market>, CandlesResponse> {
    public static final String HTTPS_IDEX_IO = "https://idex.io/";

    private final SideTabSection sideTabSection = IdexSideTabSection.create();

    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private final MainTabSection mainTabSection = MainTabSection.builder()
            .marketsComboBoxValueChangeFunction(this::getCandlesAndBuildChart)
            .addPriceBlockFunction(this::addPriceBlock)
            .marketsComboBoxLabel("IDEX Market Graphs")
            .signUpUrl("https://exchange.idex.io/")
            .feeScheduleUrl("https://help.idex.io/en/articles/3351225-what-are-the-fees-to-trade-on-idex")
            .faqUrl("https://help.idex.io/en/")
            .ethContractUrl("https://etherscan.io/address/0x2a0c0dbecc7e4d658f48e01e3fa353f44050c208")
            .newsUrl("https://cryptopanic.com/news?search=idex%20exchange")
            .create();

    private BiConsumer<MainTabSection, List<Market>> populateMarketsComboBoxFunction;

    private ExchangeTab<List<Market>> exchangeTab;

    static Predicate<Market> filterMarketPairStrings(String basePair) {
        return market -> market.getMarket().contains("-")
                && market.getMarket().split("-")[0].equalsIgnoreCase(basePair);
    }

    @Override
    public Series<Coordinate> convertCandlesDataToSeriesData(CandlesResponse candlesResponse) {
        return new Series<>(new Coordinate<>(getISOString(candlesResponse.getStart()),
                new BigDecimal(candlesResponse.getOpen()), new BigDecimal(candlesResponse.getHigh()),
                new BigDecimal(candlesResponse.getLow()), new BigDecimal(candlesResponse.getClose())));
    }

    @Override
    public ExchangeTab<List<Market>> create() {
        exchangeTab = ExchangeTab.create(mainTabSection, sideTabSection,
                populateMarketsComboBoxFunction, idexHttpService.allMarkets());

        exchangeTab.setMarketsDropdownFunction();
        return exchangeTab;
    }

    @Override
    public void afterPropertiesSet() {

        populateMarketsComboBoxFunction = (mainTabSectionVal, marketList) ->
                mainTabSection.populateMarketDataComboBoxes(marketList
                        .stream()
                        .map(Market::getMarket)
                        .collect(toCollection(TreeSet::new)));

        showExchangeInfo();
    }

    @Override
    public void showExchangeInfo() {

        idexHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfoDetails = ExchangeInfoDetails.create()
                            .home(HTTPS_IDEX_IO)
                            .clock(exchange.getServerTime() + "")
                            .address(exchange.getEthereumDepositContractAddress())
                            .price(exchange.getEthUsdPrice())
                            .gas(exchange.getGasPrice())
                            .makerFee(exchange.getMakerFeeRate())
                            .takerFee(exchange.getTakerFeeRate())
                            .makerTradeMin(exchange.getMakerTradeMinimum())
                            .volume(exchange.getVolume24hUsd())
                            .withdrawlMin(exchange.getWithdrawMinimum());

                    sideTabSection.getInfoLayout().add(exchangeInfoDetails);
                    Optional.ofNullable(UI.getCurrent()).ifPresent(UI::push);
                }).log().subscribe();
    }

    private void addPriceBlock(VaadinService vaadinService, UI currentUI,
                               VaadinSession vaadinSession, String basePair) {

        final Icon spinner = setSpinner(currentUI, mainTabSection);
        mainTabSection.clearDisplayArea();

        idexHttpService.marketsFlux()
                .delaySubscription(Duration.ofMillis(100))
                .delayElements(Duration.ofMillis(100))
                .filter(filterMarketPairStrings(basePair))
                .subscribe(market ->

                        idexHttpService.tickers(market.getMarket())
                                .filter(list -> !list.isEmpty())
                                .doOnSuccess(tickersResponses -> {
                                    UI.setCurrent(currentUI);
                                    VaadinService.setCurrent(vaadinService);
                                    VaadinSession.setCurrent(vaadinSession);

                                    final var ticker = tickersResponses.get(0);

                                    currentUI.access(() -> {

                                        final Mono<List<Trade>> tradesFlux = idexHttpService.allTrades(ticker.getMarket());

                                        final Function<List<Trade>, String[]> extractTimesFunction = tradesList -> tradesList.stream()
                                                .map(Trade::getTime)
                                                .map(time -> Instant.ofEpochMilli(time).toString())
                                                .toArray(String[]::new);

                                        final Function<List<Trade>, String[]> extractPriceSeriesFunction = tradesList -> tradesList.stream()
                                                .map(Trade::getPrice)
                                                .toArray(String[]::new);

                                        final PriceBlock.PriceBlockBuilder<List<Trade>> priceBlock = PriceBlock
                                                .builder(Animator.init(currentUI), ticker.getOpen(), ticker.getClose())
                                                .setLabel(ticker.getMarket())
                                                .setPrice(ticker.getClose())
                                                .setDelta(ticker.getPercentChange())
                                                .setHigh(ticker.getHigh())
                                                .setLow(ticker.getLow())
                                                .setVaadinService(vaadinService)
                                                .setCurrentUI(currentUI)
                                                .setTradesFlux(tradesFlux)
                                                .setExtractPriceSeriesFunction(extractPriceSeriesFunction)
                                                .setExtractTimesFunction(extractTimesFunction);

                                        currentUI.getPage().retrieveExtendedClientDetails(extendedClientDetails -> {
                                            DateTimeFormatter formatter =
                                                    DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                                                            .withLocale(vaadinSession.getLocale())
                                                            .withZone(ZoneId.of(extendedClientDetails.getTimeZoneId()));

                                            priceBlock.setTime(formatter.format(Instant.ofEpochMilli((ticker.getTime()))));
                                        });


                                        mainTabSection.removeFromTicker(spinner);
                                        mainTabSection.addToTicker(priceBlock.build());
                                        currentUI.push();
                                    });
                                }).log().subscribe()
                );
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI,
                                         VaadinSession vaadinSession, String market) {

        buildCandleStickChart(idexHttpService.candles(market),
                vaadinService,
                currentUI,
                market,
                mainTabSection);
    }
}
