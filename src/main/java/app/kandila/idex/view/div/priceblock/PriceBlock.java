package app.kandila.idex.view.div.priceblock;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.CustomIconFactory;
import app.kandila.idex.view.common.DialogWithControls;
import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.div.DeltaDirection;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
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
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import static app.kandila.idex.view.common.CryptoImageFactory.getCryptoIconForTradingPair;
import static java.lang.Double.parseDouble;

public class PriceBlock extends Div {
    PriceBlock() {
        super();
    }

    public static PriceBlockBuilder builder(Animator animator, String open, String close) {
        return new PriceBlockBuilder(animator, open, close);
    }

    public static Image getIconImage(String label) {

        try {
            return getCryptoIconForTradingPair(label);
        } catch (IOException e) {
            return new Image();
        }
    }

    public static class PriceBlockBuilder<T> {
        private final HorizontalLayout headerBlock = CenterHorLayout.create();

        private final VerticalLayout priceBlock = CenterVertLayout.create();

        private final HorizontalLayout deltaLine = CenterHorLayout.create();

        private HorizontalLayout controlsLine = CenterHorLayout.create();

        private Label label;

        private Label price;

        private Label delta;

        private Icon deltaIcon;

        private Animator animator;

        private String open;

        private String close;

        private String high;

        private String low;

        private String time;

        private DeltaDirection deltaDirection;

        private VaadinService vaadinService;

        private UI currentUI;

        private Mono<List<T>> tradesFlux;

        private Function<List<T>, String[]> extractTimesFunction;

        private Function<List<T>, String[]> extractPriceSeriesFunction;

        public PriceBlockBuilder(Animator animator, String open, String close) {
            this.animator = animator;
            this.open = Optional.ofNullable(open).orElse("0");
            this.close = Optional.ofNullable(close).orElse("0");

            priceBlock.setSpacing(false);
        }

        public PriceBlockBuilder setLabel(String label) {
            this.label = new Label(label);
            return this;
        }

        public PriceBlockBuilder setPrice(String price) {
            this.price = new Label(price);
            return this;
        }

        public PriceBlockBuilder setDelta(String delta) {
            this.delta = new Label(delta + "%");
            return this;
        }

        public PriceBlockBuilder setTime(String time) {
            this.time = time;
            return this;
        }

        public PriceBlockBuilder setHigh(String high) {
            this.high = high;
            return this;
        }

        public PriceBlockBuilder setLow(String low) {
            this.low = low;
            return this;
        }

        public PriceBlockBuilder setVaadinService(VaadinService vaadinService) {
            this.vaadinService = vaadinService;
            return this;
        }

        public PriceBlockBuilder setCurrentUI(UI currentUI) {
            this.currentUI = currentUI;
            return this;
        }

        public PriceBlockBuilder setTradesFlux(Mono<List<T>> tradesFlux) {
            this.tradesFlux = tradesFlux;
            return this;
        }

        public PriceBlockBuilder<T> setExtractTimesFunction(Function<List<T>, String[]> extractTimesFunction) {
            this.extractTimesFunction = extractTimesFunction;
            return this;
        }

        public PriceBlockBuilder<T> setExtractPriceSeriesFunction(Function<List<T>, String[]> extractPriceSeriesFunction) {
            this.extractPriceSeriesFunction = extractPriceSeriesFunction;
            return this;
        }

        public PriceBlock build() {

            final PriceBlock pb = new PriceBlock();
            pb.setClassName("basic-panel");

            if (open.isEmpty()) {
                open = "0";
            }
            if (close.isEmpty()) {
                close = "0";
            }

            if (parseDouble(open) >= parseDouble(close)) {
                deltaDirection = DeltaDirection.NEGATIVE;
            } else {
                deltaDirection = DeltaDirection.POSITIVE;
            }

            switch (deltaDirection) {
                case POSITIVE:
                    deltaIcon = new Icon(VaadinIcon.ANGLE_UP);
                    deltaIcon.setColor("#008000");
                    this.price.setClassName("delta-up");
                    this.delta.setClassName("delta-up");
                    break;
                case NEGATIVE:
                    deltaIcon = new Icon(VaadinIcon.ANGLE_DOWN);
                    deltaIcon.setColor("#ff0000");
                    this.price.setClassName("delta-down");
                    this.delta.setClassName("delta-down");
                    break;
            }

            headerBlock.add(getIconImage(label.getText()), label);
            deltaLine.add(delta, deltaIcon);

            final Label timestamp = new Label(time);
            timestamp.setClassName("timestamp");

            final var buyIcon = CustomIconFactory
                    .getIcon(FontAwesome.Solid.SHOPPING_CART, CustomIconFactory.IconSize.SMALL, "Purchase Token on DEX");

            final var chartIcon = CustomIconFactory
                    .getIcon(FontAwesome.Solid.CHART_LINE, CustomIconFactory.IconSize.SMALL, "View details and price history");

            final var buyLink =
                    NewTabAnchor.create(String.format("https://loopring.io/trade/%s", label.getText()), buyIcon);


            controlsLine.add(buyLink, chartIcon);
            final DialogWithControls detailsDialog = DialogWithControls.create(label.getText() + " Details");
            detailsDialog.setWidth("75%");


            chartIcon.addClickListener(onclick -> {
                detailsDialog.open();
                getPriceHistoryChart(label.getText(), detailsDialog,
                        tradesFlux, vaadinService, currentUI, extractTimesFunction, extractPriceSeriesFunction);
            });

            priceBlock.add(headerBlock, new Hr(),
                    price, deltaLine, new Hr(),
                    timestamp, new Hr(),
                    controlsLine);

            pb.add(priceBlock);

            animator.prepareComponent(pb)
                    .registerEntranceAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.EntranceAnimation.class)
                            .withSpeed(Speed.slow)
                            .withEffect(EntranceEffect.flipInY));

            return pb;
        }

        public void getPriceHistoryChart(String token, DialogWithControls dialog,
                                         Mono<List<T>> trades, VaadinService vaadinService, UI currentUI,
                                         Function<List<T>, String[]> extractTimesFunction,
                                         Function<List<T>, String[]> extractPriceSeriesFunction) {

            trades.log()
                    .subscribe(tradesList -> {
                        UI.setCurrent(currentUI);
                        VaadinService.setCurrent(vaadinService);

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
                                        .withText(token + " Price History")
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

                        currentUI.access(() -> {
                            dialog.add(apexCharts);
                            currentUI.push();
                        });
                    });
        }
    }
}
