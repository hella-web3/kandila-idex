package app.kandila.idex.view.priceblock;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.Delay;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;
import de.mekaso.vaadin.addon.compani.effect.Speed;

import java.util.Optional;

public class PriceBlock extends Div {
    HorizontalLayout headerBlock = CenterHorLayout.create();

    VerticalLayout priceBlock = CenterVertLayout.create();

    HorizontalLayout deltaLine = CenterHorLayout.create();

    private Label label;

    private Label price;

    private Label delta;

    private Icon deltaIcon;

    private DeltaDirection deltaDirection;

    PriceBlock(Animator animator, String open, String close) {
        super();
    }

    public static PriceBlockBuilder builder(Animator animator, String open, String close) {
        return new PriceBlockBuilder(animator, open, close);
    }

    public static IronIcon getIcon(String label) {
        if (label.contains("ETH")) {
            return FontAwesome.Brands.ETHEREUM.create();
        } else if (label.contains("BTC")) {
            return FontAwesome.Brands.BITCOIN.create();
        }

        return FontAwesome.Solid.COINS.create();
    }

    public static class PriceBlockBuilder {
        private Label label;

        private Label price;

        private Label delta;

        private Icon deltaIcon;

        private Animator animator;

        private String open;

        private String close;

        private DeltaDirection deltaDirection;

        private HorizontalLayout headerBlock = CenterHorLayout.create();

        private VerticalLayout priceBlock = CenterVertLayout.create();

        private HorizontalLayout deltaLine = CenterHorLayout.create();

        public PriceBlockBuilder(Animator animator, String open, String close) {
            this.animator = animator;
            this.open = Optional.ofNullable(open).orElse("0");
            this.close = Optional.ofNullable(close).orElse("0");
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
            this.delta = new Label(delta);
            return this;
        }

        public PriceBlock build() {

            final PriceBlock pb = new PriceBlock(animator, open, close);

            pb.setClassName("basic-panel");

            if (Double.parseDouble(open) >= Double.parseDouble(close)) {
                deltaDirection = DeltaDirection.NEGATIVE;
            } else {
                deltaDirection = DeltaDirection.POSITIVE;
            }

            switch (deltaDirection) {
                case POSITIVE:
                    deltaIcon = new Icon(VaadinIcon.ANGLE_UP);
                    deltaIcon.setColor("#008000");
                    break;
                case NEGATIVE:
                    deltaIcon = new Icon(VaadinIcon.ANGLE_DOWN);
                    deltaIcon.setColor("#ff0000");
                    break;
            }

            switch (deltaDirection) {
                case POSITIVE:
                    this.price.setClassName("delta-up");
                    break;
                case NEGATIVE:
                    this.price.setClassName("delta-down");
                    break;
            }

            switch (deltaDirection) {
                case POSITIVE:
                    this.delta.setClassName("delta-up");
                    break;
                case NEGATIVE:
                    this.delta.setClassName("delta-down");
                    break;
            }

            headerBlock.add(getIcon(label.getText()), label);
            deltaLine.add(delta, FontAwesome.Solid.PERCENTAGE.create(), deltaIcon);
            priceBlock.add(headerBlock, new Hr(), price, deltaLine);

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
