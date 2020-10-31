package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterVertLayout;
import com.github.appreciated.apexcharts.ApexChartsBuilder;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.LegendBuilder;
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
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import org.springframework.beans.factory.InitializingBean;
import reactor.core.publisher.Mono;

import java.text.NumberFormat;
import java.util.List;

public interface ExchangeTabFactory<T, U> extends InitializingBean {
    ExchangeTab<T> create();

    void showExchangeInfo();

    default ApexChartsBuilder buildCandleStickChart(Series[] seriesData) {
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

    default void buildCandleStickChart(Mono<List<U>> candleMono,
                                       VaadinService vaadinService,
                                       UI currentUI,
                                       String market,
                                       MainTabSection mainTabSection) {

        mainTabSection.clearDisplayArea();
        mainTabSection.showLoading();

        candleMono.doOnSuccess(candlesResponses -> {

            final Series<Coordinate>[] seriesData = candlesResponses.stream()
                    .map(this::convertCandlesDataToSeriesData)
                    .toArray(size -> new Series[candlesResponses.size()]);

            final ApexChartsBuilder candleStickChartBuilder = buildCandleStickChart(seriesData)
                    .withTitle(TitleSubtitleBuilder.get().withText(market).build())
                    .withLegend(LegendBuilder.get().withShow(false).build())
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

    Series<Coordinate> convertCandlesDataToSeriesData(U candlesResponse);

    static String getDelta(String open, String close) {

        if(open.isEmpty() || close.isEmpty()) {
            return "";
        }

        final Double openVal = Double.parseDouble(open);
        final Double closeVal = Double.parseDouble(close);

        NumberFormat numberFormat = NumberFormat.getNumberInstance();
        numberFormat.setMaximumFractionDigits(2);

        return numberFormat.format(openVal/closeVal);
    }
}
