package app.kandila.idex.view.tabs.dex;

import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class SideTabSection extends VerticalLayout {
    private Details infoDetails;

    private Details socialAndLinksDetails;

    private VerticalLayout infoLayout;

    private VerticalLayout socialAndLinksLayout;

    public SideTabSection(HorizontalLayout[] socialLinks, String detailsLabel) {
        super();

        infoLayout = createLayout();
        infoDetails = createInfoDetails(infoLayout, detailsLabel);
        socialAndLinksLayout = createSocialAndLinksLayout(socialLinks);
        socialAndLinksDetails = createSocialAndLinksDetails(socialAndLinksLayout);

        add(infoDetails, socialAndLinksDetails);
    }

    private static Details createInfoDetails(VerticalLayout infoLayout, String detailsLabel) {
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

    public VerticalLayout createSocialAndLinksLayout(HorizontalLayout[] links) {
        final var vertLayout = new VerticalLayout();
        vertLayout.add(links);

        return vertLayout;
    }
}
