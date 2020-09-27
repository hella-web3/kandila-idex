package app.kandila.idex.view;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.server.VaadinServiceInitListener;

public class DrawerContent extends VerticalLayout {

    public DrawerContent(Tabs menu) {



        setSizeFull();
        setPadding(false);
        setSpacing(false);
        getThemeList().set("spacing-s", true);
        setAlignItems(FlexComponent.Alignment.STRETCH);
        HorizontalLayout logoLayout = new HorizontalLayout();
        logoLayout.setId("logo");
        logoLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        logoLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        Image drawerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila Logo");
        drawerLogo.setHeight("140px");
        logoLayout.add(drawerLogo);

        add(logoLayout, menu);
    }
}
