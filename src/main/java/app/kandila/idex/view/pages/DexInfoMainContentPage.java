package app.kandila.idex.view.pages;

import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.model.loopring.LoopringMarket;
import app.kandila.idex.view.Footer;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.tabs.dex.DexInfoTabs;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import app.kandila.idex.view.tabs.dex.idex.IdexExchangeTabFactory;
import app.kandila.idex.view.tabs.dex.loopring.LoopringExchangeTabFactory;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static java.util.Objects.nonNull;

@SpringComponent
public class DexInfoMainContentPage extends ContentPage implements InitializingBean {
    final CenterHorLayout mainSectionLayout = CenterHorLayout.create();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    @Autowired
    private IdexExchangeTabFactory idexExchangeTabFactory;

    @Autowired
    private LoopringExchangeTabFactory loopringExchangeTabFactory;

    private ExchangeTab<List<Market>> idexTab;

    private ExchangeTab<LoopringMarket> loopRingTab;

    private ExchangeTab currentTab;

    {
        mainSectionTabLayout.setWidthFull();
        mainSectionTabLayout.add(DexInfoTabs.create(this));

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
        idexTab = idexExchangeTabFactory.create();
        loopRingTab = loopringExchangeTabFactory.create();

        setDexTab(idexTab);
    }

    public void setDexTab(ExchangeTab newTab) {
        if (nonNull(currentTab)) {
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
