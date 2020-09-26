package app.kandila.idex.view;

import app.kandila.idex.service.IdexHttpServiceImpl;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Route
public class MainView extends AppLayout implements InitializingBean {
    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private Text serverTime = new Text("Toggle using mouse, Enter and Space keys.");

    public MainView() {

        setPrimarySection(AppLayout.Section.DRAWER);
        Image img = new Image("https://i.imgur.com/GPpnszs.png", "Vaadin Logo");
        img.setHeight("44px");
        addToNavbar(new DrawerToggle(), img, new Tabs(new Tab("Home"), new Tab("About")));
        Tabs tabs = new Tabs(new Tab("Home"), new Tab("About"));
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        addToDrawer(tabs);

        Details details = new Details("Server Time: ", serverTime);

        setContent(details);
    }

    @Override
    public void afterPropertiesSet() {
        idexHttpService.time()
                .doOnEach(timeSignal -> serverTime.setText(timeSignal.get().getServerTime().toString()))
                .subscribe();
    }
}