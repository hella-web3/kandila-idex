package app.kandila.idex.view.tabs.dex.loopring;

import app.kandila.idex.model.loopring.LoopringCandleData;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.service.loopring.LoopringHttpServiceImpl;
import app.kandila.idex.view.priceblock.PriceBlock;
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
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

import static app.kandila.idex.view.tabs.dex.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.dex.ExchangeTabFactory.getDelta;
import static app.kandila.idex.view.tabs.dex.MainTabSection.setSpinner;

@SpringComponent
public class LoopringExchangeTabFactory implements ExchangeTabFactory<LoopringMarket, LoopringCandleData> {
    @Autowired
    LoopringHttpServiceImpl loopringHttpService;

    private SideTabSection sideTabSection = LoopringSideTabSection.create();

    private LoopringMainTabSection mainTabSection = LoopringMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    private BiConsumer<MainTabSection, LoopringMarket> mainTabSectionFunction;

    private ExchangeTab<LoopringMarket> exchangeTab;

    @Override
    public ExchangeTab<LoopringMarket> create() {
        exchangeTab = ExchangeTab
                .create(mainTabSection, sideTabSection, mainTabSectionFunction, loopringHttpService.markets());

        exchangeTab.setMarketsDropdownFunction();
        return exchangeTab;
    }

    @Override
    public void afterPropertiesSet() {

        mainTabSectionFunction = (mainTabSectionVal, loopringMarket) ->
                mainTabSectionVal.tokenComboBox().setItems(loopringMarket.getData().stream().map(market -> market.getMarket()));

        showExchangeInfo();
    }

    @Override
    public void showExchangeInfo() {
        loopringHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfoDetails = ExchangeInfoDetails.create()
                            .home("https://loopring.io/")
                            .address(exchange.getData().getExchangeAddress());

                    sideTabSection.getInfoLayout().add(exchangeInfoDetails);
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();
    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {

        final Icon spinner = setSpinner(currentUI, mainTabSection);
        mainTabSection.clearDisplayArea();

        loopringHttpService.markets()
                .delaySubscription(Duration.ofMillis(100))
                .subscribe(marketObject -> {

                    final var marketParam = marketObject.getData()
                            .stream()
                            .map(market -> market.getMarket())
                            .collect(Collectors.joining(","));

                    loopringHttpService.tickers(marketParam)
                            .doOnSuccess(loopringTicker -> {
                                UI.setCurrent(currentUI);
                                VaadinService.setCurrent(vaadinService);

                                loopringTicker.getData().stream()
                                        .filter(ticker -> !ticker.getOpenPrice().isEmpty()
                                                && !ticker.getOpenPrice().isEmpty())
                                        .forEach(ticker ->
                                                currentUI.access(() -> {

                                                    final PriceBlock priceBlock = PriceBlock
                                                            .builder(Animator.init(currentUI), ticker.getOpenPrice(), ticker.getClosingPrice())
                                                            .setLabel(ticker.getTradingPairId())
                                                            .setPrice(ticker.getHighestBidPrice())
                                                            .setDelta(getDelta(ticker.getOpenPrice(), ticker.getClosingPrice())).build();

                                                    mainTabSection.removeFromTicker(spinner);
                                                    mainTabSection.addToTicker(priceBlock);
                                                    currentUI.push();
                                                })
                                        );
                            }).log().subscribe();
                });
    }

    @Override
    public Series<Coordinate> convertCandlesDataToSeriesData(LoopringCandleData candlesResponse) {
        return new Series<>(new Coordinate<>(getISOString(Long.parseLong(candlesResponse.getStartTime())),
                new BigDecimal(candlesResponse.getOpeningPrice()), new BigDecimal(candlesResponse.getHighestPrice()),
                new BigDecimal(candlesResponse.getLowestPrice()), new BigDecimal(candlesResponse.getClosingPrice())));
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

        buildCandleStickChart(loopringHttpService.candles(market)
                        .map(loopringCandle -> loopringCandle.getData()),
                vaadinService,
                currentUI,
                market,
                mainTabSection);
    }
}
