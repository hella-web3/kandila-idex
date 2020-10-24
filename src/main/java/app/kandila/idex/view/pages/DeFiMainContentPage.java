package app.kandila.idex.view.pages;

import app.kandila.idex.model.compound.Ctoken;
import app.kandila.idex.service.compound.CompoundHttpServiceImpl;
import app.kandila.idex.view.Footer;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.FileNotFoundException;
import java.util.Objects;

import static app.kandila.idex.view.common.CryptoIconFactory.getCryptoIcon;
import static java.util.Comparator.comparing;

@SpringComponent
public class DeFiMainContentPage extends ContentPage implements InitializingBean {
    final HorizontalLayout mainSectionLayout = new HorizontalLayout();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    final Tabs cryptoTabs = new Tabs();

    @Autowired
    CompoundHttpServiceImpl compoundHttpService;

    private ExchangeTab currentTab;

    {
        mainSectionTabLayout.setWidthFull();
        //mainSectionTabLayout.add(DexInfoTabs.create(this));
        mainSectionTabLayout.add(new Label("Compound"));

        mainSectionLayout.add();
        mainSectionLayout.setWidthFull();
        mainSectionLayout.setHeightFull();

        setWidthFull();
        add(mainSectionTabLayout,
                mainSectionLayout,
                Footer.create()
        );

        cryptoTabs.setOrientation(Tabs.Orientation.VERTICAL);
    }

    @Override
    public void afterPropertiesSet() {


    }

    public void setupSideTabs() {
        final UI ui = UI.getCurrent();

        compoundHttpService.ctokens()
                .doOnSuccess(ctokenList -> {
                    UI.setCurrent(ui);

                    ctokenList.getCtokenList().stream()
                            .sorted(comparing(Ctoken::getUnderlyingName))
                            .forEach(ctoken -> {
                                final Tab tab = new Tab();
                                Image image;
                                try {
                                    image = getCryptoIcon(ctoken.getSymbol(), ui);
                                } catch (FileNotFoundException e) {
                                    image = new Image();
                                }

                                if (Objects.nonNull(image)) {
                                    tab.add(image);
                                }

                                tab.add(new Label(ctoken.getName()));
                                cryptoTabs.add(tab);
                            });

                    ui.access(() -> {
                        mainSectionLayout.add(cryptoTabs);
                        ui.push();
                    });
                }).log().subscribe();
    }
}
