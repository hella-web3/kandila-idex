package app.kandila.idex.view.tabs;

import app.kandila.idex.view.MainView;
import app.kandila.idex.view.pages.DexInfoMainContentPage;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

public class DexInfoTabs extends Tabs {
    final Image idexLogo;

    final Image loopringLogo;

    final Tab tab1;

    final Tab tab2;

    final DexInfoMainContentPage mainView;

    private DexInfoTabs(DexInfoMainContentPage mainView) {
        super();
        this.mainView = mainView;

        idexLogo = new Image("frontend/img/IDEX-Logo-small.png", "IDEX Logo");
        idexLogo.setWidth("100px");
        loopringLogo = new Image("frontend/img/loopring-logo.png", "Loopring Logo");
        idexLogo.setWidth("100px");

        tab1 = new Tab(idexLogo);
        tab1.setId("idexInfoTab");
        tab1.setSelected(true);

        tab2 = new Tab(loopringLogo);
        tab2.setId("loopringInfoTab");

        add(tab1, tab2);
        addSelectedChangeListener(onChange -> {

            final var tabName = onChange.getSelectedTab().getId().get();

            switch(tabName) {
                case "idexInfoTab": mainView.setDexTab(mainView.getIdexTab()); break;
                case "loopringInfoTab" : mainView.setDexTab(mainView.getLoopRingTab()); break;
            }
        });
    }

    public static DexInfoTabs create(DexInfoMainContentPage mainView) {
        return new DexInfoTabs(mainView);
    }
}
