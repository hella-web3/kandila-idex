package app.kandila.idex.convert;

import app.kandila.idex.model.idex.rest.Ticker;
import app.kandila.idex.model.idex.rest.Trade;
import app.kandila.idex.view.common.ApexChartFactory;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.DialogWithControls;
import app.kandila.idex.view.common.IconFactory;
import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.div.DeltaDirection;
import app.kandila.idex.view.div.priceblock.PriceBlock;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.github.appreciated.apexcharts.ApexCharts;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.server.VaadinService;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;
import org.springframework.core.convert.converter.Converter;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;

import static app.kandila.idex.view.common.CryptoImageFactory.getCryptoIconForTradingPair;
import static app.kandila.idex.view.common.UiAnimationFactory.entranceAnimation;
import static java.lang.Double.parseDouble;

public class IdexTickerToPriceBlock implements Converter<Ticker, PriceBlock> {

    @Override
    public PriceBlock convert(Ticker ticker) {

        final UI currentUi = ticker.currentUi().get();
        final VaadinService vaadinService = ticker.vaadinService().get();

        final PriceBlock pb = new PriceBlock();
        pb.setClassName("basic-panel");

        pb.setPrice(new Label(ticker.getClose()));
        pb.setLabel(new Label(ticker.getMarket()));
        pb.setHigh(ticker.getHigh());
        pb.setLow(ticker.getLow());
        pb.setOpen(ticker.getOpen());
        pb.setClose(ticker.getClose());


        if (ticker.getOpen().isEmpty()) {
            pb.setOpen("0");
        }
        if (ticker.getClose().isEmpty()) {
            pb.setClose("0");
        }

        if (parseDouble(pb.getOpen()) >= parseDouble(pb.getClose())) {
            pb.setDeltaDirection(DeltaDirection.NEGATIVE);
        } else {
            pb.setDeltaDirection(DeltaDirection.POSITIVE);
        }

        switch (pb.getDeltaDirection()) {
            case POSITIVE:
                final Icon deltaIcon = new Icon(VaadinIcon.ANGLE_UP);
                deltaIcon.setColor("#008000");
                pb.setDeltaIcon(deltaIcon);

                final Label priceLabel = new Label(ticker.getClose());
                priceLabel.setClassName("delta-up");
                pb.setPrice(priceLabel);

                final Label deltaLabel = new Label(ticker.getPercentChange() + " %");
                deltaLabel.setClassName("delta-up");
                pb.setDelta(deltaLabel);

                break;

            case NEGATIVE:
                final Icon deltaIcon2 = new Icon(VaadinIcon.ANGLE_UP);
                deltaIcon2.setColor("#ff0000");
                pb.setDeltaIcon(deltaIcon2);

                final Label priceLabel2 = new Label(ticker.getClose());
                priceLabel2.setClassName("delta-down");
                pb.setPrice(priceLabel2);

                final Label deltaLabel2 = new Label(ticker.getPercentChange() + " %");
                deltaLabel2.setClassName("delta-down");
                pb.setDelta(deltaLabel2);

                break;
        }

        final CenterHorLayout headerBlock = CenterHorLayout.create();
        headerBlock.add(getIconImage(pb.getLabel().getText()), pb.getLabel());

        final CenterHorLayout deltaLine = CenterHorLayout.create();
        deltaLine.add(pb.getDelta(), pb.getDeltaIcon());

        final Label timestamp = new Label("time");
        timestamp.setClassName("timestamp");

        final var buyIcon = IconFactory
                .getIcon(FontAwesome.Solid.SHOPPING_CART, IconFactory.IconSize.SMALL, "Purchase Token on DEX");

        final var chartIcon = IconFactory
                .getIcon(FontAwesome.Solid.CHART_LINE, IconFactory.IconSize.SMALL, "View details and price history");

        final var buyLink =
                NewTabAnchor.create(String.format("https://loopring.io/trade/%s", pb.getLabel().getText()), buyIcon);

        final CenterHorLayout controlsLine = CenterHorLayout.create();
        controlsLine.add(buyLink, chartIcon);
        final DialogWithControls detailsDialog = DialogWithControls.create(pb.getLabel().getText() + " Details");
        detailsDialog.setWidth("75%");

/*        chartIcon.addClickListener(onclick -> {
            detailsDialog.open();
            pb.getPriceHistoryChart(pb.getLabel().getText(), detailsDialog,
                    pb.getTradesFlux());
        });*/

        pb.add(headerBlock, new Hr(),
                pb.getPrice(), deltaLine, new Hr(),
                timestamp, new Hr(),
                controlsLine);

        entranceAnimation(currentUi, pb, Speed.slow, EntranceEffect.flipInY);

        return pb;
    }

    public static Image getIconImage(String label) {

        try {
            return getCryptoIconForTradingPair(label);
        } catch (IOException e) {
            return new Image();
        }
    }

/*    public void getPriceHistoryChart(String token, DialogWithControls dialog,
                                     Mono<List<T>> trades) {

        trades.log()
                .subscribe(tradesList -> {
                    UI.setCurrent(currentUI);
                    VaadinService.setCurrent(vaadinService);

                    final ApexCharts apexCharts = ApexChartFactory
                            .lineChart(token + " Price History", tradesList,
                                    extractTimesFunction, extractPriceSeriesFunction);

                    currentUI.access(() -> {
                        dialog.add(apexCharts);
                        currentUI.push();
                    });
                });
    }*/
}
