package app.kandila.idex.view.priceblock;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;

import java.io.IOException;
import java.util.Optional;

import static app.kandila.idex.view.common.CryptoIconFactory.getCryptoIconForTradingPair;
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

    public static class PriceBlockBuilder {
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

            final var buyLink =
                    NewTabAnchor.create(String.format("https://loopring.io/trade/%s", label.getText()), FontAwesome.Solid.SHOPPING_CART.create());

            controlsLine.add(buyLink);

            priceBlock.add(headerBlock, new Hr(),
                    price, deltaLine, new Label("Open: " + open), new Label("Close: " + close), new Label("High: " + high), new Label("Low: " + low), new Hr(),
                    timestamp, new Hr(),
                    buyLink);

            pb.add(priceBlock);

            animator.prepareComponent(pb)
                    .registerEntranceAnimation(AnimationBuilder
                            .createBuilder()
                            .create(AnimationTypes.EntranceAnimation.class)
                            .withSpeed(Speed.slow)
                            .withEffect(EntranceEffect.flipInY));

            return pb;
        }
    }
}
