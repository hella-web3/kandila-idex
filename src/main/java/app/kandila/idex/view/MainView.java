package app.kandila.idex.view;

import app.kandila.idex.view.navbar.LeftMenu;
import app.kandila.idex.view.navbar.RightMenu;
import app.kandila.idex.view.pages.ContentPage;
import app.kandila.idex.view.pages.DeFiMainContentPage;
import app.kandila.idex.view.pages.DexInfoMainContentPage;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.page.Push;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.PreDestroy;

@SpringComponent
@Push
@Theme(value = Lumo.class, variant = Lumo.LIGHT)
@CssImport("css/main-view.css")
@Route
@PWA(name = "Kandila Main", shortName = "Kandila", enableInstallPrompt = false)
public class MainView extends AppLayout implements InitializingBean {
    @Autowired
    DexInfoMainContentPage dexInfoMainContentPage;

    @Autowired
    DeFiMainContentPage deFiMainContentPage;

    public MainView() {

        setPrimarySection(Section.NAVBAR);
        addToNavbar(LeftMenu.create(), RightMenu.create());
        setDrawerOpened(false);

        addToDrawer(DrawerContent.create(this));
    }

    @PreDestroy
    public void onExit() {
        UI.getCurrent().getSession().close();
        UI.getCurrent().close();
    }

    @Override
    public void afterPropertiesSet() {
        setContent(dexInfoMainContentPage);
    }

    public void changeToDexInfoMainContentPage() {
        setContent(dexInfoMainContentPage);
    }

    public void changeToDeFiInfoMainContentPage() {
        setContent(deFiMainContentPage);

        deFiMainContentPage.setupSideTabs();
    }
}