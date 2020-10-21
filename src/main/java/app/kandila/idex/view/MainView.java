package app.kandila.idex.view;

import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.navbar.LeftMenu;
import app.kandila.idex.view.navbar.RightMenu;
import app.kandila.idex.view.tabs.DexInfoTabs;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.idex.IdexExchangeTabFactory;
import app.kandila.idex.view.tabs.loopring.LoopringExchangeTabFactory;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Push;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static java.util.Objects.nonNull;

@Push
@SpringComponent
@Theme(value = Lumo.class, variant = Lumo.LIGHT)
@CssImport("css/main-view.css")
@Route
@PWA(name = "Kandila Main", shortName = "Kandila", enableInstallPrompt = false)
public class MainView extends AppLayout implements InitializingBean {
    @Autowired
    private IdexExchangeTabFactory idexExchangeTabFactory;

    @Autowired
    private LoopringExchangeTabFactory loopringExchangeTabFactory;

    private VerticalLayout mainContentSection;

    private ExchangeTab<List<Market>> idexTab;

    private ExchangeTab<LoopringMarket> loopRingTab;

    private ExchangeTab currentTab;

    final CenterHorLayout mainSectionLayout = CenterHorLayout.create();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    final VerticalLayout fullPage = new VerticalLayout();

    public MainView() {

        setPrimarySection(Section.NAVBAR);
        addToNavbar(LeftMenu.create(), RightMenu.create());
        setDrawerOpened(false);

        final Tabs tabs = new Tabs(new Tab("Basic DEX Info"), new Tab("Charts"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(new DrawerContent());
    }

    @Override
    public void afterPropertiesSet() {
        idexTab = idexExchangeTabFactory.create();
        loopRingTab = loopringExchangeTabFactory.create();

        mainContentSection = createMainContentPage();
        setContent(mainContentSection);
    }

    private VerticalLayout createMainContentPage() {

        mainSectionTabLayout.setWidthFull();
        mainSectionTabLayout.add(DexInfoTabs.create(this));

        setDexTab(idexTab);
        mainSectionLayout.setWidthFull();
        mainSectionLayout.setHeightFull();

        fullPage.setWidthFull();
        fullPage.add(mainSectionTabLayout,
                mainSectionLayout,
                Footer.create()
        );

        return fullPage;
    }

    public void setDexTab(ExchangeTab newTab) {
        if(nonNull(currentTab)) {
            mainSectionLayout.remove(currentTab);
        }
        mainSectionLayout.add(newTab);
        currentTab = newTab;
    }

    public ExchangeTab getIdexTab() {
        return idexTab;
    }

    public ExchangeTab getLoopRingTab() {
        return loopRingTab;
    }
}