package app.kandila.idex.view.tabs;

import app.kandila.idex.service.IdexHttpServiceImpl;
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
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;

@SpringComponent
public class IdexMainTab extends VerticalLayout implements InitializingBean {
    private Label loadingText = new Label("");

    private ProgressBar progressBar = new ProgressBar();

    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private ComboBox<String> idexTokens = new ComboBox<>();

    private ApexChartsBuilder candleStickChartBuilder;

    {

        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        loadingText.setText("Loading Chart...");
        loadingText.setVisible(false);


        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
        setWidthFull();
        setHeightFull();

        idexTokens.addValueChangeListener(onChange ->
                getCandlesAndBuildChart(VaadinService.getCurrent(), UI.getCurrent())
        );

        idexTokens.setLabel("IDEX Tokens");

        add(idexTokens, loadingText, progressBar);
    }

    @Override
    public void afterPropertiesSet() {

        idexHttpService.assets()
                .doOnSuccess(assetList -> {
                        idexTokens.setItems(assetList.stream().map(asset -> asset.getName() + " " + asset.getSymbol()));
                        UI.getCurrent().push();
                })
                .subscribe();
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI) {

        progressBar.setVisible(true);
        loadingText.setVisible(true);

        idexHttpService.candles()
                .doOnSuccess(candlesResponses -> {

                    final Series<Coordinate>[] seriesData = candlesResponses.stream()
                            .map(candlesResponse ->
                                    new Series<Coordinate>(new Coordinate<>(getISOString(candlesResponse.getStart()),
                                            new BigDecimal(candlesResponse.getOpen()), new BigDecimal(candlesResponse.getHigh()),
                                            new BigDecimal(candlesResponse.getLow()), new BigDecimal(candlesResponse.getClose()))))
                            .toArray(size -> new Series[candlesResponses.size()]);

                    candleStickChartBuilder = buildCandleStickChart(seriesData)
                            .withPlotOptions(PlotOptionsBuilder.get()
                                    .withCandlestick(CandlestickBuilder.get()
                                            .withColors(ColorsBuilder.get()
                                                    .withDownward("#B22222")
                                                    .withUpward("#32CD32")
                                                    .build())
                                            .build())
                                    .build());

                    candleStickChartBuilder.withTitle(TitleSubtitleBuilder.get()
                            .withText(candleStickChartBuilder.getClass().getSimpleName()).build());

                    VaadinService.setCurrent(vaadinService);
                    UI.setCurrent(currentUI);

                    final var status = UI.getCurrent().access(() -> {

                        HorizontalLayout horizontalLayout = new HorizontalLayout();
                        horizontalLayout.setWidthFull();
                        horizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
                        horizontalLayout.setAlignSelf(FlexComponent.Alignment.CENTER);
                        horizontalLayout.setAlignItems(FlexComponent.Alignment.CENTER);
                        horizontalLayout.add(new Hr(), new Text("CandleStick Graph"), candleStickChartBuilder.build());

                        add(horizontalLayout);
                        progressBar.setVisible(false);
                        loadingText.setVisible(false);
                        UI.getCurrent().push();
                    });
                }).log().subscribe();
    }

    private ApexChartsBuilder buildCandleStickChart(Series[] seriesData) {
        return ApexChartsBuilder.get().withChart(ChartBuilder.get()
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
