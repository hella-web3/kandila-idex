package app.kandila.idex.view;

import app.kandila.idex.model.idex.rest.Asset;
import app.kandila.idex.service.cbpro.CoinbaseProRSocketWssServiceImpl;
import app.kandila.idex.view.tabs.IdexMainTab;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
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

import static com.vaadin.flow.component.icon.VaadinIcon.BELL_O;
import static com.vaadin.flow.component.icon.VaadinIcon.USER;
import static com.vaadin.flow.component.icon.VaadinIcon.WALLET;

@Push
@SpringComponent
@Theme(value = Lumo.class, variant = Lumo.LIGHT)
@CssImport("css/main-view.css")
@Route
@PWA(name = "Kandila Main", shortName = "Kandila", enableInstallPrompt = false)
public class MainView extends AppLayout implements InitializingBean {
    Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");

    @Autowired
    private IdexMainTab idexMainTab;

    @Autowired
    private CoinbaseProRSocketWssServiceImpl coinbaseProRSocketWssService;

    private Text errorDebugText = new Text("");

    private Grid<Asset> assets = new Grid();

    private Details candlesDetails = new Details();

    private VerticalLayout mainContentSection;

    public MainView() {

        setPrimarySection(Section.NAVBAR);


        HorizontalLayout leftMenu = new HorizontalLayout();
        DrawerToggle drawerToggle = new DrawerToggle();
        drawerToggle.setIcon(logo);
        drawerToggle.setWidth("140px");
        drawerToggle.setHeightFull();
        drawerToggle.setClassName("basic-padding");
        leftMenu.add(drawerToggle);
        leftMenu.setPadding(true);
        leftMenu.setJustifyContentMode(FlexComponent.JustifyContentMode.START);
        leftMenu.setAlignSelf(FlexComponent.Alignment.START);
        leftMenu.setAlignItems(FlexComponent.Alignment.START);
        leftMenu.setMargin(true);
        leftMenu.setSpacing(true);


        Button userMenuButton = new Button(USER.create());
        ContextMenu contextMenu = contextMenu();
        contextMenu.setTarget(userMenuButton);

        HorizontalLayout horizontalLayout = new HorizontalLayout();
        horizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        horizontalLayout.setAlignItems(FlexComponent.Alignment.END);
        horizontalLayout.setPadding(true);
        horizontalLayout.setClassName("pull-right");
        horizontalLayout.add(new Button(BELL_O.create()), new Button(WALLET.create()), userMenuButton);
        addToNavbar(drawerToggle, horizontalLayout);
    }

    @Override
    public void afterPropertiesSet() {
        Tabs tabs = new Tabs(new Tab("Basic DEX Info"), new Tab("Charts"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(new DrawerContent(tabs));

        mainContentSection = createMainContentPage(logo, tabs);
        setContent(mainContentSection);
    }

    private VerticalLayout createMainContentPage(Image logo, Tabs tabs) {

        Image idexLogo = new Image("frontend/img/IDEX-Logo-small.png", "Kandila Logo");
        logo.setWidth("100px");

        Tab tab1 = new Tab(idexLogo);
        Tab tab2 = new Tab("Tab two");
        Tab tab3 = new Tab("Tab three");
        Tabs dexTabs = new Tabs(tab1, tab2, tab3);
        tabs.setFlexGrowForEnclosedTabs(1);
        tabs.setHeightFull();

        HorizontalLayout mainSectionTabLayout = new HorizontalLayout(dexTabs);
        mainSectionTabLayout.setWidthFull();
        mainSectionTabLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        mainSectionTabLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        mainSectionTabLayout.setSpacing(true);
        mainSectionTabLayout.setPadding(true);
        mainSectionTabLayout.setMargin(true);


        HorizontalLayout mainSectionLayout = new HorizontalLayout(idexMainTab);
        mainSectionLayout.setSpacing(true);
        mainSectionLayout.setPadding(true);
        mainSectionLayout.setMargin(true);
        mainSectionLayout.setWidthFull();
        mainSectionLayout.setHeightFull();


        final VerticalLayout fullPage = new VerticalLayout();
        fullPage.setWidthFull();
        fullPage.add(mainSectionTabLayout,
                mainSectionLayout,
                new Footer(errorDebugText)
        );

        return fullPage;
    }

    private ContextMenu contextMenu() {
        ContextMenu contextMenu = new ContextMenu();
        contextMenu.setOpenOnClick(true);

        Label message = new Label("-");

        contextMenu.addItem("Profile",
                e -> message.setText("Clicked on the first item"));

        contextMenu.addItem("Settings",
                e -> message.setText("Clicked on the second item"));

        return contextMenu;
    }
}