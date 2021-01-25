package app.kandila.idex.convert;

import app.kandila.idex.model.loopring.LoopringTickerData;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.DialogWithControls;
import app.kandila.idex.view.common.IconFactory;
import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.div.DeltaDirection;
import app.kandila.idex.view.div.priceblock.PriceBlock;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.server.VaadinService;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;
import org.springframework.core.convert.converter.Converter;

import java.io.IOException;
import java.text.NumberFormat;

import static app.kandila.idex.view.common.CryptoImageFactory.getCryptoIconForTradingPair;
import static app.kandila.idex.view.common.UiAnimationFactory.entranceAnimation;
import static java.lang.Double.parseDouble;

public class LoopringTickerToPriceBlock implements Converter<LoopringTickerData, PriceBlock> {

    @Override
    public PriceBlock convert(LoopringTickerData ticker) {

        final UI currentUi = ticker.currentUi().get();
        final VaadinService vaadinService = ticker.vaadinService().get();

        final PriceBlock pb = new PriceBlock();
        pb.setClassName("basic-panel");

        pb.setPrice(new Label(ticker.getClosingPrice()));
        pb.setLabel(new Label(ticker.getTradingPairId()));
        pb.setHigh(ticker.getHighestPrice());
        pb.setLow(ticker.getLowestPrice());
        pb.setOpen(ticker.getOpenPrice());
        pb.setClose(ticker.getClosingPrice());


        if (ticker.getOpenPrice().isEmpty()) {
            pb.setOpen("0");
        }
        if (ticker.getClosingPrice().isEmpty()) {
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

                final Label priceLabel = new Label(ticker.getClosingPrice());
                priceLabel.setClassName("delta-up");
                pb.setPrice(priceLabel);

                final Label deltaLabel = new Label(getDelta(ticker.getOpenPrice(), ticker.getClosingPrice()) + " %");
                deltaLabel.setClassName("delta-up");
                pb.setDelta(deltaLabel);

                break;

            case NEGATIVE:
                final Icon deltaIcon2 = new Icon(VaadinIcon.ANGLE_UP);
                deltaIcon2.setColor("#ff0000");
                pb.setDeltaIcon(deltaIcon2);

                final Label priceLabel2 = new Label(ticker.getClosingPrice());
                priceLabel2.setClassName("delta-down");
                pb.setPrice(priceLabel2);

                final Label deltaLabel2 = new Label(getDelta(ticker.getOpenPrice(), ticker.getClosingPrice()) + " %");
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

        entranceAnimation(ticker.currentUi().get(), pb, Speed.slow, EntranceEffect.flipInY);

        return pb;
    }

    public static Image getIconImage(String label) {

        try {
            return getCryptoIconForTradingPair(label);
        } catch (IOException e) {
            return new Image();
        }
    }

    private String getDelta(String open, String close) {

        if (open.isEmpty() || close.isEmpty()) {
            return "";
        }

        final var openVal = Double.parseDouble(open);
        final var closeVal = Double.parseDouble(close);

        final var numberFormat = NumberFormat.getNumberInstance();
        numberFormat.setMaximumFractionDigits(2);

        return numberFormat.format(openVal / closeVal);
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
