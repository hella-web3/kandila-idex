package app.kandila.idex.view.pages;

import app.kandila.idex.model.compound.Ctoken;
import app.kandila.idex.service.compound.CompoundHttpServiceImpl;
import app.kandila.idex.view.Footer;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CryptoImageFactory;
import app.kandila.idex.view.tabs.defi.DefiTabContent;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

import static app.kandila.idex.view.common.CryptoImageFactory.getCryptoImage;
import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.toMap;

@SpringComponent
public class DeFiMainContentPage extends ContentPage implements InitializingBean {
    final HorizontalLayout mainSectionLayout = new HorizontalLayout();

    final Div mainSectionContent = new Div();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    final Tabs cryptoTabs = new Tabs();

    @Autowired
    CompoundHttpServiceImpl compoundHttpService;

    private Map<String, Ctoken> cryptoTabMap;

    private ExchangeTab currentTab;

    {
        mainSectionTabLayout.setWidthFull();
        mainSectionTabLayout.add(new Label("Compound"));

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
                .doOnSuccess(ctokenResponse -> {
                    UI.setCurrent(ui);

                    cryptoTabMap = ctokenResponse.getCtokenList()
                            .stream()
                            .collect(toMap(Ctoken::getSymbol,
                                    Function.identity()));

                    cryptoTabs.add(ctokenResponse.getCtokenList()
                            .stream()
                            .sorted(comparing(Ctoken::getUnderlyingName))
                            .map(ctoken -> addCryptoTab(ctoken, ui))
                            .toArray(size -> new Tab[ctokenResponse.getCtokenList().size()])
                    );

                    cryptoTabs.addSelectedChangeListener(onChange -> {
                        final var tabContentKey = onChange.getSelectedTab().getId().get();
                        setCurrentDefiTabContent(createDefiTabContent(cryptoTabMap.get(tabContentKey)));
                    });

                    ui.access(() -> {
                        mainSectionLayout.add(cryptoTabs, mainSectionContent);
                        ui.push();
                    });
                }).log().subscribe();
    }

    public void setCurrentDefiTabContent(DefiTabContent defiTabContent) {
        mainSectionContent.removeAll();
        mainSectionContent.add(defiTabContent);
        mainSectionContent.setWidthFull();
        mainSectionLayout.setWidthFull();
    }

    private Tab addCryptoTab(Ctoken ctoken, UI ui) {
        final Tab tab = new Tab();
        Image image;
        try {
            image = CryptoImageFactory.getCryptoImage(ctoken.getSymbol(), ui);
        } catch (FileNotFoundException e) {
            image = new Image();
        }

        if (Objects.nonNull(image)) {
            tab.add(image);
        }

        final var label = new Label(ctoken.getName());
        label.setClassName("side-tab");

        tab.add(label);
        tab.setId(ctoken.getSymbol());
        tab.setClassName("side-tab");

        return tab;
    }

    private DefiTabContent createDefiTabContent(Ctoken ctoken) {
        final DefiTabContent defiTabContent = DefiTabContent.create(ctoken);

        return defiTabContent;
    }
}
