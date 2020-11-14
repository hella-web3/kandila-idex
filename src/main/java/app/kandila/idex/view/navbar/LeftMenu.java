package app.kandila.idex.view.navbar;

import app.kandila.idex.view.common.BottomTooltip;
import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class LeftMenu extends HorizontalLayout {
    private final Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");

    private LeftMenu() {
        final var menuIcon = FontAwesome.Solid.BARS.create();
        menuIcon.setClassName("content-menu");

        final DrawerToggle drawerToggle = new DrawerToggle();
        drawerToggle.setIcon(menuIcon);
        drawerToggle.setClassName("basic-padding");
        logo.setHeightFull();
        logo.setClassName("external-link");
        logo.setId("nav-bar-kandila-logo");


        final var newTabAnchor =
                NewTabAnchor.create("https://info.kandila.app/", logo);

        add(drawerToggle, newTabAnchor);
        setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        setAlignSelf(FlexComponent.Alignment.START);
        setAlignItems(FlexComponent.Alignment.START);
        setSpacing(true);
    }

    public static LeftMenu create() {
        return new LeftMenu();
    }
}
