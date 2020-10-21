package app.kandila.idex.view.tabs;

import app.kandila.idex.view.common.CenterHorLayout;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class SideTabSection extends VerticalLayout {
    protected CenterHorLayout idexInfoLayout;

    protected Details idexInfo;

    public SideTabSection(Details idexInfo) {
        super();
        this.idexInfo = idexInfo;

        add(idexInfo);
    }
}
