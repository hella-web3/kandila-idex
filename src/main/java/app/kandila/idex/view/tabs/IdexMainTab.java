package app.kandila.idex.view.tabs;

import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.priceblock.PriceBlock;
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
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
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
public class IdexMainTab extends VerticalLayout implements InitializingBean {
    final HorizontalLayout tickerLayout = CenterHorLayout.create();

    private final IdexHttpServiceImpl idexHttpService;

    private Label loadingText = new Label("");

    private ProgressBar progressBar = new ProgressBar();

    private ComboBox<String> idexTokens = new ComboBox<>();

    private VerticalLayout currentChart = CenterVertLayout.create();

    private ApexChartsBuilder candleStickChartBuilder;

    private CenterHorLayout idexInfoLayout = createIdexInfoLayout();

    private Details idexInfo = new Details("IDEX Exchange Info", idexInfoLayout);

    {
        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);

        idexInfo.addContent(idexInfoLayout);
        add(idexInfo, tickerLayout, currentChart);

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
        setWidthFull();
        setHeightFull();

        idexTokens.addValueChangeListener(onChange ->
                getCandlesAndBuildChart(VaadinService.getCurrent(), UI.getCurrent(), onChange.getValue())
        );

        final var button = new Button("View Tokens");
        button.addClickListener(onClick -> addTicker(VaadinService.getCurrent(), UI.getCurrent()));

        idexTokens.setLabel("IDEX Markets");

        add(button, idexTokens, loadingText, progressBar);
    }

    @Autowired
    public IdexMainTab(IdexHttpServiceImpl idexHttpService) {
        this.idexHttpService = idexHttpService;
    }

    private static CenterHorLayout createIdexInfoLayout() {
        final var layout = CenterHorLayout.create();

        final Icon homeIcon = new Icon(VaadinIcon.HOME_O);
        final Anchor homeLink = NewTabAnchor.create("https://idex.market/", homeIcon);

        layout.add(homeLink, new Icon(VaadinIcon.INFO_CIRCLE_O), new Label(" Fees: 0.2% Taker | 0.1% Maker + gas"));

        return layout;
    }

    @Override
    public void afterPropertiesSet() {

        idexHttpService.allMarkets()
                .doOnSuccess(marketList -> {
                    idexTokens.setItems(marketList.stream().map(market -> market.getMarket()));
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

            tickerLayout.add(spinner);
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

                                        tickerLayout.remove(spinner);
                                        tickerLayout.add(priceBlock);
                                        currentUI.push();
                                    });
                                }).log().subscribe()
                );
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

        progressBar.setVisible(true);
        loadingText.setVisible(true);

        idexHttpService.candles(market)
                .doOnSuccess(candlesResponses -> {

                    final Series<Coordinate>[] seriesData = candlesResponses.stream()
                            .map(candlesResponse ->
                                    new Series<Coordinate>(new Coordinate<>(getISOString(candlesResponse.getStart()),
                                            new BigDecimal(candlesResponse.getOpen()), new BigDecimal(candlesResponse.getHigh()),
                                            new BigDecimal(candlesResponse.getLow()), new BigDecimal(candlesResponse.getClose()))))
                            .toArray(size -> new Series[candlesResponses.size()]);

                    candleStickChartBuilder = buildCandleStickChart(seriesData)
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

                        updateCurrentChart(verticalLayout);
                        progressBar.setVisible(false);
                        loadingText.setVisible(false);
                        UI.getCurrent().push();
                    });
                }).log().subscribe();
    }

    private void updateCurrentChart(VerticalLayout verticalLayout) {
        remove(currentChart);
        currentChart = verticalLayout;
        add(currentChart);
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
