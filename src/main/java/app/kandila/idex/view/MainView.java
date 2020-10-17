package app.kandila.idex.view;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.navbar.LeftMenu;
import app.kandila.idex.view.navbar.RightMenu;
import app.kandila.idex.view.tabs.IdexMainTab;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Image;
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

@Push
@SpringComponent
@Theme(value = Lumo.class, variant = Lumo.LIGHT)
@CssImport("css/main-view.css")
@Route
@PWA(name = "Kandila Main", shortName = "Kandila", enableInstallPrompt = false)
public class MainView extends AppLayout implements InitializingBean {
    @Autowired
    private IdexMainTab idexMainTab;

    private VerticalLayout mainContentSection;

    public MainView() {

        setPrimarySection(Section.NAVBAR);
        addToNavbar(LeftMenu.create(), RightMenu.create());
    }

    @Override
    public void afterPropertiesSet() {
        final Tabs tabs = new Tabs(new Tab("Basic DEX Info"), new Tab("Charts"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(new DrawerContent(tabs));

        mainContentSection = createMainContentPage(tabs);
        setContent(mainContentSection);
    }

    private VerticalLayout createMainContentPage(Tabs tabs) {

        final Image idexLogo = new Image("frontend/img/IDEX-Logo-small.png", "Kandila Logo");
        idexLogo.setWidth("100px");

        final var tab1 = new Tab(idexLogo);
        Tab tab2 = new Tab("...");
        Tabs dexTabs = new Tabs(tab1, tab2);
        tabs.setFlexGrowForEnclosedTabs(1);
        tabs.setHeightFull();

        final var mainSectionTabLayout = CenterHorLayout.create();
        mainSectionTabLayout.setWidthFull();
        mainSectionTabLayout.add(dexTabs);

        final var mainSectionLayout = CenterHorLayout.create();
        mainSectionLayout.add(idexMainTab);
        mainSectionLayout.setWidthFull();
        mainSectionLayout.setHeightFull();

        final var fullPage = new VerticalLayout();
        fullPage.setWidthFull();
        fullPage.add(mainSectionTabLayout,
                mainSectionLayout,
                new Footer()
        );

        return fullPage;
    }
}