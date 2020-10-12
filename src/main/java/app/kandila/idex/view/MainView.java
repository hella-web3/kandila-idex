package app.kandila.idex.view;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.menu.ProfileMenu;
import app.kandila.idex.view.tabs.IdexMainTab;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dependency.CssImport;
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
import de.mekaso.vaadin.addon.compani.AnimatedComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import de.mekaso.vaadin.addon.compani.animation.AnimationBuilder;
import de.mekaso.vaadin.addon.compani.animation.AnimationTypes;
import de.mekaso.vaadin.addon.compani.effect.AnimationEffect;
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
    private final Image logo = new Image("frontend/img/kandila-logo-hor1.png", "Kandila Logo");

    @Autowired
    private IdexMainTab idexMainTab;

    private VerticalLayout mainContentSection;

    public MainView() {

        setPrimarySection(Section.NAVBAR);


        final var leftMenu = new HorizontalLayout();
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


        final var userMenuButton = new Button(USER.create());
        final ProfileMenu contextMenu = ProfileMenu.create();
        contextMenu.setTarget(userMenuButton);

        final var horizontalLayout = new HorizontalLayout();
        horizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        horizontalLayout.setAlignItems(FlexComponent.Alignment.END);
        horizontalLayout.setPadding(true);
        horizontalLayout.setClassName("pull-right");
        horizontalLayout.add(new Button(BELL_O.create()), new Button(WALLET.create()), userMenuButton);
        addToNavbar(drawerToggle, horizontalLayout);
    }

    @Override
    public void afterPropertiesSet() {
        final Tabs tabs = new Tabs(new Tab("Basic DEX Info"), new Tab("Charts"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(new DrawerContent(tabs));

        mainContentSection = createMainContentPage(logo, tabs);
        setContent(mainContentSection);
    }

    private VerticalLayout createMainContentPage(Image logo, Tabs tabs) {

        final Image idexLogo = new Image("frontend/img/IDEX-Logo-small.png", "Kandila Logo");
        logo.setWidth("100px");

        final var tab1 = new Tab(idexLogo);
        Tab tab2 = new Tab("More Coming soon");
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