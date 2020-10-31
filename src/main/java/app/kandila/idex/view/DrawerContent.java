package app.kandila.idex.view;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.common.NewTabAnchor;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

public class DrawerContent extends VerticalLayout {
    private final MainView mainView;

    private DrawerContent(MainView mainView) {
        this.mainView = mainView;

        final Tab dexInfoTab = new Tab("Dex Info");
        dexInfoTab.setId("dexInfoTab");
        final Tab defiInfoTab = new Tab("Defi Info");
        defiInfoTab.setId("defiInfoTab");
        final Tab arbitrageDashboardTab = new Tab("Arbitrage Dashboard");
        arbitrageDashboardTab.setId("arbitrageDashboardTab");

        final Tabs mainTabs = new Tabs(dexInfoTab, defiInfoTab);
        mainTabs.setOrientation(Tabs.Orientation.VERTICAL);
        setSizeFull();
        getThemeList().set("spacing-s", true);
        setAlignItems(FlexComponent.Alignment.STRETCH);

        mainTabs.addSelectedChangeListener(onChange -> {

            final var tabName = onChange.getSelectedTab().getId().get();

            switch (tabName) {
                case "dexInfoTab":
                    mainView.changeToDexInfoMainContentPage();
                    break;
                case "defiInfoTab":
                    mainView.changeToDeFiInfoMainContentPage();
                    break;
            }
        });

        final HorizontalLayout logoLayout = CenterHorLayout.create();
        final var drawerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila Logo");
        drawerLogo.setHeight("140px");
        logoLayout.add(drawerLogo);

        final var promoArea = CenterVertLayout.create();
        final var earnPage =
                NewTabAnchor.create("https://medium.com/kandila/start-your-cryptocurrency-journey-and-build-an-interest-bearing-portfolio-for-zero-cost-6a3833ab3211",
                        new Label("Earn Free Cryptocurrency"));
        final var linkedinLearning =
                NewTabAnchor.create("https://linkedin-learning.pxf.io/432Nn",
                        new Label("Learn about the Blockchain(30-day trial)"));

        promoArea.add(earnPage,linkedinLearning);

        add(logoLayout, mainTabs, new Hr(), promoArea);
    }

    public static DrawerContent create(MainView mainView) {
        return new DrawerContent(mainView);
    }
}
