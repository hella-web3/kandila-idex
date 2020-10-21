package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import app.kandila.idex.view.tabs.SideTabSection;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class IdexSideTabSection extends SideTabSection {
    public IdexSideTabSection(Details idexInfo) {
        super(idexInfo);
    }

    public static SideTabSection create() {

        return new IdexSideTabSection(createInfoDetails());
    }

    protected static Details createInfoDetails() {
        return new Details("IDEX Exchange Info", createInfoLayout());
    }

    protected static CenterVertLayout createInfoLayout() {

        final Icon homeIcon = new Icon(VaadinIcon.HOME_O);
        final Anchor homeLink = NewTabAnchor.create("https://idex.market/", homeIcon);

        final var centerVertLayout = CenterVertLayout.create();
        centerVertLayout.add(homeLink,
                new Icon(VaadinIcon.INFO_CIRCLE_O),
                new Label(" Fees: 0.2% Taker | 0.1% Maker + gas"));

        return centerVertLayout;
    }
}
