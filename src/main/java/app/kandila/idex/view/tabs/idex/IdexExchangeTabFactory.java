package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.service.idex.IdexHttpServiceImpl;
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
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

import static app.kandila.idex.view.tabs.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.MainTabSection.setSpinner;

@SpringComponent
public class IdexExchangeTabFactory implements ExchangeTabFactory<List<Market>> {
    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private SideTabSection sideTabSection = IdexSideTabSection.create();

    private IdexMainTabSection mainTabSection = IdexMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    private BiConsumer<MainTabSection, List<Market>> mainTabSectionFunction;

    private ExchangeTab<List<Market>> exchangeTab;

    @Override
    public ExchangeTab<List<Market>> create() {
        exchangeTab = ExchangeTab.create(mainTabSection, sideTabSection,
                mainTabSectionFunction, idexHttpService.allMarkets());

        exchangeTab.setMarketsDropdownFunction();
        return exchangeTab;
    }

    @Override
    public void afterPropertiesSet() {

        mainTabSectionFunction = (mainTabSectionVal, marketList) ->
                mainTabSection.tokenComboBox().setItems(marketList.stream().map(market -> market.getMarket()));

        showExchangeInfo();
    }

    @Override
    public void showExchangeInfo() {

        idexHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfoDetails = ExchangeInfoDetails.create()
                            .home("https://loopring.io/")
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
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();
    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {

        final Icon spinner = setSpinner(currentUI, mainTabSection);

        idexHttpService.marketsFlux()
                .delaySubscription(Duration.ofMillis(100))
                .delayElements(Duration.ofMillis(200))
                .subscribe(market ->

                        idexHttpService.tickers(market.getMarket())
                                .filter(list -> !list.isEmpty())
                                .doOnSuccess(tickersResponses -> {
                                    UI.setCurrent(currentUI);
                                    VaadinService.setCurrent(vaadinService);

                                    final var ticker = tickersResponses.get(0);

                                    currentUI.access(() -> {

                                        final PriceBlock priceBlock = PriceBlock
                                                .builder(Animator.init(currentUI), ticker.getOpen(), ticker.getClose())
                                                .setLabel(ticker.getMarket())
                                                .setPrice(ticker.getClose())
                                                .setDelta(ticker.getPercentChange()).build();

                                        mainTabSection.getTickerLayout().remove(spinner);
                                        mainTabSection.getTickerLayout().add(priceBlock);
                                        currentUI.push();
                                    });
                                }).log().subscribe()
                );
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

        mainTabSection.showLoading();

        idexHttpService.candles(market)
                .doOnSuccess(candlesResponses -> {

                    final Series<Coordinate>[] seriesData = candlesResponses.stream()
                            .map(candlesResponse ->
                                    new Series<Coordinate>(new Coordinate<>(getISOString(candlesResponse.getStart()),
                                            new BigDecimal(candlesResponse.getOpen()), new BigDecimal(candlesResponse.getHigh()),
                                            new BigDecimal(candlesResponse.getLow()), new BigDecimal(candlesResponse.getClose()))))
                            .toArray(size -> new Series[candlesResponses.size()]);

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
