package app.kandila.idex.view.tabs.idex;

import app.kandila.idex.view.common.CenterHorLayout;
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

    protected static CenterHorLayout createInfoLayout() {

        final Icon homeIcon = new Icon(VaadinIcon.HOME_O);
        final Anchor homeLink = NewTabAnchor.create("https://idex.market/", homeIcon);
        CenterHorLayout centerHorLayout = CenterHorLayout.create();
        centerHorLayout.add(homeLink, new Icon(VaadinIcon.INFO_CIRCLE_O), new Label(" Fees: 0.2% Taker | 0.1% Maker + gas"));

        return centerHorLayout;
    }
}
