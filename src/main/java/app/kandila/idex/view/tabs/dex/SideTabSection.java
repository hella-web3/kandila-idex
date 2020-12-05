package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.DialogWithControls;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.componentfactory.Tooltip;
import com.vaadin.componentfactory.TooltipAlignment;
import com.vaadin.componentfactory.TooltipPosition;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class SideTabSection extends VerticalLayout {
    private final FontAwesome.Solid.Icon infoDetailsIcon;

    private final FontAwesome.Solid.Icon socialAndLinksDetailsIcon;

    private Details infoDetails;

    private Details socialAndLinksDetails;

    private VerticalLayout infoLayout;

    private ExchangeSocialDetails socialAndLinksLayout;

    private final Dialog infoDetailsDialog;

    private final Dialog socialAndLinksDetailsDialog;

    public SideTabSection(ExchangeSocialDetails socialAndLinksLayout, String detailsLabel) {
        super();
        setPadding(true);

        infoLayout = createLayout();
        infoDetails = createInfoDetails(detailsLabel, infoLayout);
        infoDetails.setOpened(true);
        infoDetailsDialog = DialogWithControls.create("DEX Details",infoDetails);

        socialAndLinksDetails = createSocialAndLinksDetails(socialAndLinksLayout);
        socialAndLinksDetails.setOpened(true);
        socialAndLinksDetailsDialog = DialogWithControls.create("Social Media Links",socialAndLinksLayout);

        infoDetailsIcon = FontAwesome.Solid.INFO_CIRCLE.create();
        infoDetailsIcon.addClickListener(onClick -> infoDetailsDialog.open());
        infoDetailsIcon.setClassName("context-menu");

        socialAndLinksDetailsIcon = FontAwesome.Solid.HASHTAG.create();
        socialAndLinksDetailsIcon.addClickListener(onClick -> socialAndLinksDetailsDialog.open());
        socialAndLinksDetailsIcon.setClassName("context-menu");

        add(CenterHorLayout.create(infoDetailsIcon),
                CenterHorLayout.create(socialAndLinksDetailsIcon));
    }

    private static Details createInfoDetails(String detailsLabel, VerticalLayout infoLayout) {
        return new Details(detailsLabel, infoLayout);
    }

    private static Details createSocialAndLinksDetails(VerticalLayout socialAndLinksLayout) {
        return new Details("Social & Links", socialAndLinksLayout);
    }

    private static VerticalLayout createLayout() {

        final var vertLayout = new VerticalLayout();

        return vertLayout;
    }

    public VerticalLayout getInfoLayout() {
        return infoLayout;
    }
}
