package app.kandila.idex.view.tabs;

import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.view.MainView;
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
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import reactor.core.publisher.SignalType;

import java.math.BigDecimal;
import java.time.Instant;

@SpringComponent
public class IdexMainTab extends VerticalLayout implements InitializingBean {

    private ComboBox<String> idexTokens = new ComboBox<>();

    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private ApexChartsBuilder candleStickChartBuilder;

    {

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

        add(idexTokens);
    }

    @Override
    public void afterPropertiesSet() {

        VaadinService vaadinService = MainView.vaadinService();
        UI ui = MainView.UI();

        idexHttpService.assets()
                .doOnEach(assetSignal -> {
                    if (assetSignal.getType().equals(SignalType.ON_NEXT)) {
                        final var assetList = assetSignal.get();

                        System.out.println("vaadinService = " + vaadinService);
                        System.out.println("ui = " + ui);
                        System.out.println("assetList = " + assetList);

                        idexTokens.setItems(assetList.stream().map(asset -> asset.getName() + " " + asset.getSymbol()));
                    }
                }).subscribe();
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI) {
        idexHttpService.candles()
                .doOnEach(assetSignal -> {
                    if (assetSignal.getType().equals(SignalType.ON_NEXT)) {
                        final var candlesResponses = assetSignal.get();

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

                        UI.getCurrent().access(() -> {

                            HorizontalLayout horizontalLayout = new HorizontalLayout();
                            horizontalLayout.setHeight("700px");
                            horizontalLayout.setWidth("900px");
                            horizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
                            horizontalLayout.setAlignSelf(FlexComponent.Alignment.CENTER);
                            horizontalLayout.setAlignItems(FlexComponent.Alignment.CENTER);
                            horizontalLayout.add(new Hr(), new Text("CandleStick Graph"), candleStickChartBuilder.build());

                            add(horizontalLayout);
                        });
                    }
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
