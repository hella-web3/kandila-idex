package app.kandila.idex.view.navbar;

import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class LeftMenu extends HorizontalLayout {
    private final Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");

    private LeftMenu() {
        final var menuIcon = new Icon(VaadinIcon.MENU);
        final DrawerToggle drawerToggle = new DrawerToggle();
        drawerToggle.setIcon(menuIcon);
        drawerToggle.setClassName("basic-padding");
        logo.setWidth("120px");
        logo.setHeightFull();

        add(drawerToggle, logo);
        setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        setAlignSelf(FlexComponent.Alignment.START);
        setAlignItems(FlexComponent.Alignment.START);
        setSpacing(true);
    }

    public static LeftMenu create() {
        return new LeftMenu();
    }
}
