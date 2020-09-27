package app.kandila.idex.view;

import app.kandila.idex.model.idex.rest.Asset;
import app.kandila.idex.model.idex.rest.CandlesResponse;
import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.service.cbpro.CoinbaseProRSocketWssServiceImpl;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Hr;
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
import static com.vaadin.flow.component.icon.VaadinIcon.TWITTER;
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

    @Autowired
    private CoinbaseProRSocketWssServiceImpl coinbaseProRSocketWssService;

    private Text errorDebugText = new Text("");

    private Text serverTime = new Text("");

    private Grid<Asset> assets = new Grid();

    private Grid<CandlesResponse> candlesResponseGrid = new Grid();

    public MainView() {

        setPrimarySection(Section.NAVBAR);

        Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");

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

        Tabs tabs = new Tabs(new Tab("Basic DEX Info"), new Tab("Charts"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(createDrawerContent(tabs));

        setContent(createMainContentPage(logo, tabs));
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

    private VerticalLayout createMainContentPage(Image logo, Tabs tabs) {
        Details details = new Details("Server Time: ", serverTime);
        details.setOpened(true);

        Details assetDetails = new Details("Assets: ", assets);
        assetDetails.setOpened(true);


        Details candlesDetails = new Details("Candles Data: ", candlesResponseGrid);
        assetDetails.setOpened(true);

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


        HorizontalLayout mainSectionLayout = new HorizontalLayout(details, assetDetails, candlesDetails);
        mainSectionLayout.setSpacing(true);
        mainSectionLayout.setPadding(true);
        mainSectionLayout.setMargin(true);
        mainSectionLayout.setWidthFull();

        HorizontalLayout footerSocial = new HorizontalLayout();
        footerSocial.setWidthFull();
        footerSocial.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerSocial.setAlignItems(FlexComponent.Alignment.CENTER);
        footerSocial.setSpacing(true);
        footerSocial.setPadding(true);
        footerSocial.add(new Anchor("https://telegram.com", FontAwesome.Brands.TELEGRAM_PLANE.create()),
                new Anchor("https://twitter.com", TWITTER.create()),
                new Anchor("https://medium.com", FontAwesome.Brands.MEDIUM.create())
        );

        HorizontalLayout footerInfo = new HorizontalLayout();
        footerInfo.setWidthFull();
        footerInfo.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerInfo.setAlignItems(FlexComponent.Alignment.CENTER);
        footerInfo.setSpacing(true);
        footerInfo.add(new Text("2020 Copyright Kandila | Current Version: Alpha | All rights reserved."));

        HorizontalLayout footerlinks = new HorizontalLayout();
        footerlinks.setWidthFull();
        footerlinks.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerlinks.setAlignItems(FlexComponent.Alignment.CENTER);
        footerlinks.setSpacing(true);
        footerlinks.add(new Anchor("https://telegram.com", "About Us"),
                new Anchor("https://twitter.com", "Feedback"),
                new Anchor("https://medium.com", "Blog"),
                new Anchor("https://medium.com", "Terms of Service"),
                new Anchor("https://medium.com", "Privacy Policy"),
                new Anchor("https://medium.com", "Team")
        );


        final Image footerLogo = new Image("frontend/img/kandila-logo1@2x.png", "Kandila");
        footerLogo.setHeight("250px");

        VerticalLayout footerMission = new VerticalLayout();
        footerMission.setWidthFull();
        footerMission.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        footerMission.setAlignItems(FlexComponent.Alignment.CENTER);
        footerMission.setHorizontalComponentAlignment(FlexComponent.Alignment.CENTER);
        footerMission.add(footerLogo,
                new Text("Kandila's mission is to become an Enrichment " +
                        "layer over the Decentralized Exchange Ecosystem.")
        );


        final VerticalLayout footer = new VerticalLayout(
                new Hr(),
                errorDebugText,
                footerlinks,
                footerSocial,
                footerInfo,
                footerMission);
        footer.setWidthFull();
        footer.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        final VerticalLayout fullPage = new VerticalLayout();
        fullPage.add(mainSectionTabLayout,
                mainSectionLayout,
                footer
        );

        return fullPage;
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
                }).subscribe();

        idexHttpService.candles()
                .doOnEach(assetSignal -> {
                    if (assetSignal.getType().equals(SignalType.ON_NEXT)) {
                        
                        final var candlesResponses = assetSignal.get();
                        candlesResponseGrid.setItems(candlesResponses);
                        candlesResponseGrid.addColumn(CandlesResponse::getStart).setHeader("Start");
                        candlesResponseGrid.addColumn(CandlesResponse::getHigh).setHeader("High Price");
                        candlesResponseGrid.setWidth("300px");
                    }
                }).log().subscribe();
    }
}