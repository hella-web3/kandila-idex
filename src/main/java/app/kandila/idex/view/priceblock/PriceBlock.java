package app.kandila.idex.view.priceblock;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.EntranceEffect;

public class PriceBlock extends Div {
    private Label label;

    private Label price;

    private Label delta;

    private Icon deltaIcon;

    private PriceBlock(Animator animator) {
        super();

        label = new Label("ETH");
        price = new Label("$2.45");
        price.setClassName("delta-up");
        delta = new Label("4%");
        delta.setClassName("delta-up");
        deltaIcon = new Icon(VaadinIcon.ANGLE_UP);
        deltaIcon.setColor("#008000");

        setClassName("basic-panel");

        HorizontalLayout headerBlock = CenterHorLayout.create();
        VerticalLayout priceBlock = CenterVertLayout.create();
        HorizontalLayout deltaLine = CenterHorLayout.create();

        headerBlock.add(FontAwesome.Brands.ETHEREUM.create(), label);
        deltaLine.add(delta, deltaIcon);
        priceBlock.add(headerBlock, new Hr(), price, deltaLine);

        add(priceBlock);

        animator.prepareComponent(this)
                .registerEntranceAnimation(AnimationBuilder
                        .createBuilder()
                        .create(AnimationTypes.EntranceAnimation.class)
                        .withEffect(EntranceEffect.flipInY));
    }

    public static PriceBlock create(Animator animator) {
        return new PriceBlock(animator);
    }

    public PriceBlock setLabel(Label label) {
        this.label = label;
        return this;
    }

    public PriceBlock setPrice(Label price) {
        this.price = price;
        return this;
    }

    public PriceBlock setDelta(Label delta) {
        this.delta = delta;
        return this;
    }

    public PriceBlock setDeltaIcon(Icon deltaIcon) {
        this.deltaIcon = deltaIcon;
        return this;
    }
}
