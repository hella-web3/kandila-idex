package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.SideTabSection;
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
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.ExitEffect;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@SpringComponent
public class IdexExchangeTabFactory implements InitializingBean {
    private SideTabSection idexInfoLayout = IdexSideTabSection.create();

    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private IdexMainTabSection mainTabSection = IdexMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    public ExchangeTab create() {
        return ExchangeTab.create(mainTabSection, idexInfoLayout);
    }

    @Override
    public void afterPropertiesSet() {

        idexHttpService.allMarkets()
                .doOnSuccess(marketList -> {
                    mainTabSection.getIdexTokens().setItems(marketList.stream().map(market -> market.getMarket()));
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                })
                .subscribe();
    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {

        final Icon spinner = new Icon(VaadinIcon.ROTATE_RIGHT);
        final var animator = Animator.init(currentUI);

        currentUI.access(() -> {
            animator.prepareComponent(spinner)
                    .registerEntranceAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.EntranceAnimation.class)
                            .withEffect(EntranceEffect.vortexIn));

            animator.prepareComponent(spinner)
                    .removeWithAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.ExitAnimation.class)
                            .withEffect(ExitEffect.vortexOut));

            mainTabSection.getTickerLayout().add(spinner);
            currentUI.push();
        });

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

    public String getISOString(long l) {
        return Instant.ofEpochMilli(l).toString();
    }
}
