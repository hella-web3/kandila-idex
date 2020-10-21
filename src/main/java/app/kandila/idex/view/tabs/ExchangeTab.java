package app.kandila.idex.view.tabs;

import com.vaadin.flow.component.splitlayout.SplitLayout;

import java.time.Instant;

public class ExchangeTab extends SplitLayout {
    private MainTabSection mainTabSection;

    private SideTabSection sideTabSection;

    private ExchangeTab(MainTabSection mainTabSection, SideTabSection sideTabSection) {
        super();
        this.mainTabSection = mainTabSection;
        this.sideTabSection = sideTabSection;

        setOrientation(Orientation.HORIZONTAL);
        setWidthFull();

        addToPrimary(mainTabSection);
        addToSecondary(sideTabSection);
        setSecondaryStyle("maxWidth", "300px");
        setSecondaryStyle("background-color", "#f9f9f9");
    }

    public static ExchangeTab create(MainTabSection mainTabSection, SideTabSection sideTabSection) {
        return new ExchangeTab(mainTabSection, sideTabSection);
    }

    public static String getISOString(long l) {
        return Instant.ofEpochMilli(l).toString();
    }
}
