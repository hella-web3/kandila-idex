package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.service.loopring.LoopringHttpServiceImpl;
import app.kandila.idex.view.tabs.ExchangeTab;
import app.kandila.idex.view.tabs.SideTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@SpringComponent
public class LoopringExchangeTabFactory implements InitializingBean {

    @Autowired
    LoopringHttpServiceImpl loopringHttpService;

    private SideTabSection sideTabSection = LoopringSideTabSection.create();

    private LoopringMainTabSection mainTabSection = LoopringMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    public ExchangeTab create() {
        return ExchangeTab.create(mainTabSection, sideTabSection);
    }

    @Override
    public void afterPropertiesSet() {

        loopringHttpService.markets()
                .doOnSuccess(loopringMarket -> {
                    mainTabSection.getLoopringTokens().setItems(loopringMarket.getData().stream().map(market -> market.getMarket()));
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();

        showExchangeInfo();
    }

    private void showExchangeInfo() {


    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {


    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

    }
}
