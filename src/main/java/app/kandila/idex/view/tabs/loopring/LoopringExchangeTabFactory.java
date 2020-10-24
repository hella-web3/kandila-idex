package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.service.loopring.LoopringHttpServiceImpl;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.ExchangeInfoDetails;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.ExchangeTabFactory;
import app.kandila.idex.view.tabs.MainTabSection;
import app.kandila.idex.view.tabs.SideTabSection;
import com.github.appreciated.apexcharts.ApexChartsBuilder;
import com.github.appreciated.apexcharts.config.builder.PlotOptionsBuilder;
import com.github.appreciated.apexcharts.config.builder.TitleSubtitleBuilder;
import com.github.appreciated.apexcharts.config.plotoptions.builder.CandlestickBuilder;
import com.github.appreciated.apexcharts.config.plotoptions.candlestick.builder.ColorsBuilder;
import com.github.appreciated.apexcharts.helper.Coordinate;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

import static app.kandila.idex.view.tabs.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.MainTabSection.setSpinner;

@SpringComponent
public class LoopringExchangeTabFactory implements ExchangeTabFactory<LoopringMarket> {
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
                                        .forEach(ticker ->
                                                currentUI.access(() -> {

                                                    final PriceBlock priceBlock = PriceBlock
                                                            .builder(Animator.init(currentUI), ticker.getOpenPrice(), ticker.getClosingPrice())
                                                            .setLabel(ticker.getTradingPairId())
                                                            .setPrice(ticker.getHighestBidPrice())
                                                            .setDelta("").build();

                                                    mainTabSection.removeFromTicker(spinner);
                                                    mainTabSection.addToTicker(priceBlock);
                                                    currentUI.push();
                                                })
                                        );
                            }).log().subscribe();
                });
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

        mainTabSection.showLoading();

        loopringHttpService.candles(market)
                .doOnSuccess(candlesResponses -> {

                    final Series<Coordinate>[] seriesData = candlesResponses.getData().stream()
                            .map(candlesResponse ->
                                    new Series<Coordinate>(new Coordinate<>(getISOString(Long.parseLong(candlesResponse.getStartTime())),
                                            new BigDecimal(candlesResponse.getOpeningPrice()), new BigDecimal(candlesResponse.getHighestPrice()),
                                            new BigDecimal(candlesResponse.getLowestPrice()), new BigDecimal(candlesResponse.getClosingPrice()))))
                            .toArray(size -> new Series[candlesResponses.getData().size()]);

                    final ApexChartsBuilder candleStickChartBuilder = buildCandleStickChart(seriesData)
                            .withTitle(TitleSubtitleBuilder.get().withText(market).build())
                            .withPlotOptions(PlotOptionsBuilder.get()
                                    .withCandlestick(CandlestickBuilder.get()
                                            .withColors(ColorsBuilder.get()
                                                    .withDownward("#B22222")
                                                    .withUpward("#32CD32")
                                                    .build())
                                            .build())
                                    .build());

                    VaadinService.setCurrent(vaadinService);
                    UI.setCurrent(currentUI);

                    UI.getCurrent().access(() -> {

                        final VerticalLayout verticalLayout = CenterVertLayout.create();
                        verticalLayout.setWidthFull();
                        verticalLayout.add(new Hr(), candleStickChartBuilder.build());

                        mainTabSection.updateCurrentChart(verticalLayout);
                        mainTabSection.hideLoading();
                        UI.getCurrent().push();
                    });
                }).log().subscribe();
    }
}
