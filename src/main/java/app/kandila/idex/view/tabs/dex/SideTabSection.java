package app.kandila.idex.view.tabs.dex;

import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class SideTabSection extends VerticalLayout {
    private Details infoDetails;

    private Details socialAndLinksDetails;

    private VerticalLayout infoLayout;

    private ExchangeSocialDetails socialAndLinksLayout;

    public SideTabSection(ExchangeSocialDetails socialAndLinksLayout, String detailsLabel) {
        super();

        infoLayout = createLayout();
        infoDetails = createInfoDetails(detailsLabel, infoLayout);
        socialAndLinksDetails = createSocialAndLinksDetails(socialAndLinksLayout);

        add(infoDetails, socialAndLinksDetails);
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
