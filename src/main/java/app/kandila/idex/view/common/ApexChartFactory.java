package app.kandila.idex.view.common;

import com.github.appreciated.apexcharts.ApexCharts;
import com.github.appreciated.apexcharts.ApexChartsBuilder;
import com.github.appreciated.apexcharts.config.builder.ChartBuilder;
import com.github.appreciated.apexcharts.config.builder.GridBuilder;
import com.github.appreciated.apexcharts.config.builder.StrokeBuilder;
import com.github.appreciated.apexcharts.config.builder.TitleSubtitleBuilder;
import com.github.appreciated.apexcharts.config.builder.XAxisBuilder;
import com.github.appreciated.apexcharts.config.chart.Type;
import com.github.appreciated.apexcharts.config.chart.builder.ZoomBuilder;
import com.github.appreciated.apexcharts.config.grid.builder.RowBuilder;
import com.github.appreciated.apexcharts.config.stroke.Curve;
import com.github.appreciated.apexcharts.config.subtitle.Align;
import com.github.appreciated.apexcharts.helper.Series;

import java.util.List;
import java.util.function.Function;

public class ApexChartFactory {

    public static <T> ApexCharts lineChart(String title, List<T> tradesList,
                                           Function<List<T>, String[]> extractTimesFunction,
                                           Function<List<T>, String[]> extractPriceSeriesFunction) {

        final ApexCharts apexCharts = ApexChartsBuilder.get()
                .withChart(ChartBuilder.get()
                        .withType(Type.line)
                        .withZoom(ZoomBuilder.get()
                                .withEnabled(false)
                                .build())
                        .build())
                .withStroke(StrokeBuilder.get()
                        .withCurve(Curve.straight)
                        .build())
                .withTitle(TitleSubtitleBuilder.get()
                        .withText(title)
                        .withAlign(Align.left)
                        .build())
                .withGrid(GridBuilder.get()
                        .withRow(RowBuilder.get()
                                .withColors("#f3f3f3", "transparent")
                                .withOpacity(0.4).build()
                        ).build())
                .withXaxis(XAxisBuilder.get()
                        .withCategories(extractTimesFunction.apply(tradesList))
                        .build())
                .withSeries(new Series<>("Price", extractPriceSeriesFunction.apply(tradesList)))
                .build();

        return apexCharts;
    }
}
