package app.kandila.idex.view.pages;

import app.kandila.idex.view.Footer;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;

import static java.util.Objects.nonNull;

@SpringComponent
public class DeFiMainContentPage extends ContentPage implements InitializingBean {
    final CenterHorLayout mainSectionLayout = CenterHorLayout.create();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    private ExchangeTab currentTab;

    {
        mainSectionTabLayout.setWidthFull();
        //mainSectionTabLayout.add(DexInfoTabs.create(this));
        mainSectionTabLayout.add(new Label("Defi"));

        mainSectionLayout.add(new Label("mainSectionLayout"));
        mainSectionLayout.setWidthFull();
        mainSectionLayout.setHeightFull();

        setWidthFull();
        add(mainSectionTabLayout,
                mainSectionLayout,
                Footer.create()
        );
    }

    @Override
    public void afterPropertiesSet() {

        //setDexTab(idexTab);
    }

    public void setDexTab(ExchangeTab newTab) {
        if (nonNull(currentTab)) {
            mainSectionLayout.remove(currentTab);
        }

        //mainSectionLayout.add(newTab);
        //currentTab = newTab;
    }
}
