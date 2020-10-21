package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.service.idex.IdexHttpServiceImpl;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.MainTabSection;
import app.kandila.idex.view.tabs.SideTabSection;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.github.appreciated.apexcharts.ApexChartsBuilder;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.PlotOptionsBuilder;
import com.github.appreciated.apexcharts.config.builder.TitleSubtitleBuilder;
import com.github.appreciated.apexcharts.config.builder.TooltipBuilder;
import com.github.appreciated.apexcharts.config.builder.XAxisBuilder;
import com.github.appreciated.apexcharts.config.builder.YAxisBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.plotoptions.builder.CandlestickBuilder;
import com.github.appreciated.apexcharts.config.plotoptions.candlestick.builder.ColorsBuilder;
import com.github.appreciated.apexcharts.config.xaxis.XAxisType;
import com.github.appreciated.apexcharts.helper.Coordinate;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import static app.kandila.idex.view.tabs.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.MainTabSection.setSpinner;

@SpringComponent
public class IdexExchangeTabFactory implements InitializingBean {
    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private SideTabSection sideTabSection = IdexSideTabSection.create();

    private IdexMainTabSection mainTabSection = IdexMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    private BiConsumer<MainTabSection, List<Market>> mainTabSectionFunction;

    private ExchangeTab<List<Market>> exchangeTab;

    public ExchangeTab<List<Market>> create() {
        exchangeTab =  ExchangeTab.create(mainTabSection, sideTabSection,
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

    private void showExchangeInfo() {

        idexHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfo = new VerticalLayout(
                            new HorizontalLayout(FontAwesome.Solid.HOME.create(), new Label("https://exchange.idex.io/")),
                            new HorizontalLayout(FontAwesome.Solid.CLOCK.create(), new Label(exchange.getServerTime() + "")),
                            new HorizontalLayout(FontAwesome.Brands.ETHEREUM.create(), new Label(exchange.getEthereumDepositContractAddress())),
                            new HorizontalLayout(FontAwesome.Solid.DOLLAR_SIGN.create(), new Label(exchange.getEthUsdPrice())),
                            new HorizontalLayout(FontAwesome.Solid.GAS_PUMP.create(), new Label(exchange.getGasPrice())),
                            new HorizontalLayout(new Label("Maker Fee"), new Label(exchange.getMakerFeeRate()), FontAwesome.Solid.PERCENT.create()),
                            new HorizontalLayout(new Label("Taker Fee"), new Label(exchange.getTakerFeeRate()), FontAwesome.Solid.PERCENT.create()),
                            new HorizontalLayout(new Label("Maker Trade Min"), new Label(exchange.getMakerTradeMinimum())),
                            new HorizontalLayout(new Label("Volume"), new Label(exchange.getVolume24hUsd())),
                            new HorizontalLayout(new Label("Withdrawl Min"), new Label(exchange.getWithdrawMinimum()))
                    );

                    sideTabSection.getInfoLayout().add(exchangeInfo);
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

    private ApexChartsBuilder buildCandleStickChart(Series[] seriesData) {
        return ApexChartsBuilder.get()
                .withChart(ChartBuilder.get()
                        .withType(Type.candlestick)
                        .build())
                .withSeries(seriesData)
                .withXaxis(XAxisBuilder.get()
                        .withType(XAxisType.datetime)
                        .build())
                .withYaxis(YAxisBuilder.get()
                        .withTooltip(TooltipBuilder.get()
                                .withEnabled(true)
                                .build())
                        .build());
    }
}
