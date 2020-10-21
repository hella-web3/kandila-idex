package app.kandila.idex.view.tabs;

import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class SideTabSection extends VerticalLayout {
    private Details infoDetails;

    private VerticalLayout infoLayout;

    public SideTabSection() {
        super();

        infoLayout = createInfoLayout();
        infoDetails = createInfoDetails(infoLayout);

        add(infoDetails);
    }

    protected static Details createInfoDetails(VerticalLayout infoLayout) {
        return new Details("IDEX Exchange Info", infoLayout);
    }

    protected static VerticalLayout createInfoLayout() {

        final var vertLayout = new VerticalLayout();

        return vertLayout;
    }

    public VerticalLayout getInfoLayout() {
        return infoLayout;
    }
}
