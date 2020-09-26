package app.kandila.idex.view;

import app.kandila.idex.model.rest.Asset;
import app.kandila.idex.service.IdexHttpServiceImpl;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.SignalType;

import static com.vaadin.flow.component.icon.VaadinIcon.BELL_O;
import static com.vaadin.flow.component.icon.VaadinIcon.USER;
import static com.vaadin.flow.component.icon.VaadinIcon.WALLET;

@Component
@Theme(value = Lumo.class, variant = Lumo.LIGHT)
@CssImport("css/main-view.css")
@Route
@PWA(name = "Kandila Main", shortName = "Kandila", enableInstallPrompt = false)
public class MainView extends AppLayout implements InitializingBean {
    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private Text serverTime = new Text("");

    private Grid<Asset> assets = new Grid();

    public MainView() {

        setPrimarySection(Section.NAVBAR);

        Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");
        logo.setHeight("54px");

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

        //userMenuButton.addClickListener(clickEvent -> );

        Tabs tabs = new Tabs(new Tab("Home"), new Tab("About"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(createDrawerContent(tabs));

        Details details = new Details("Server Time: ", serverTime);

        Details assetDetails = new Details("Assets: ", assets);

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

        VerticalLayout fullPage = new VerticalLayout();
        HorizontalLayout mainSectionLayout = new HorizontalLayout(details, assetDetails);
        mainSectionLayout.setSpacing(true);
        mainSectionLayout.setPadding(true);
        mainSectionLayout.setMargin(true);
        mainSectionLayout.setWidthFull();

        fullPage.add(mainSectionTabLayout, mainSectionLayout);
        setContent(fullPage);
    }

    private static com.vaadin.flow.component.Component createDrawerContent(Tabs menu) {
        VerticalLayout layout = new VerticalLayout();
        layout.setSizeFull();
        layout.setPadding(false);
        layout.setSpacing(false);
        layout.getThemeList().set("spacing-s", true);
        layout.setAlignItems(FlexComponent.Alignment.STRETCH);
        HorizontalLayout logoLayout = new HorizontalLayout();
        logoLayout.setId("logo");
        logoLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        logoLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        Image drawerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila Logo");
        drawerLogo.setHeight("140px");
        logoLayout.add(drawerLogo);
        layout.add(logoLayout, menu);
        return layout;
    }

    private ContextMenu contextMenu() {
        ContextMenu contextMenu = new ContextMenu();
        contextMenu.setOpenOnClick(true);

        Label message = new Label("-");

        contextMenu.addItem("First menu item",
                e -> message.setText("Clicked on the first item"));

        contextMenu.addItem("Second menu item",
                e -> message.setText("Clicked on the second item"));

// The created MenuItem component can be saved for later use
        MenuItem item = contextMenu.addItem("Disabled menu item",
                e -> message.setText("This cannot happen"));
        item.setEnabled(false);

        return contextMenu;
    }

    @Override
    public void afterPropertiesSet() {
        idexHttpService.time()
                .doOnEach(timeSignal -> serverTime.setText(timeSignal.get().getServerTime().toString()))
                .subscribe();

        idexHttpService.assets()
                .doOnEach(assetSignal -> {
                    if (assetSignal.getType().equals(SignalType.ON_NEXT)) {
                        final var asset = assetSignal.get();
                        assets.setItems(asset);
                        assets.addColumn(Asset::getName).setHeader("Name");
                        assets.addColumn(Asset::getSymbol).setHeader("Symbol");
                        assets.setWidth("300px");
                    }
                })
                .subscribe();
    }
}