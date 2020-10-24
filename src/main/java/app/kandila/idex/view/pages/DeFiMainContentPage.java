package app.kandila.idex.view.pages;

import app.kandila.idex.service.compound.CompoundHttpServiceImpl;
import app.kandila.idex.view.Footer;
import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.spring.annotation.SpringComponent;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@SpringComponent
public class DeFiMainContentPage extends ContentPage implements InitializingBean {
    final CenterHorLayout mainSectionLayout = CenterHorLayout.create();

    final CenterHorLayout mainSectionTabLayout = CenterHorLayout.create();

    @Autowired
    CompoundHttpServiceImpl compoundHttpService;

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

        Details details = new Details();

        compoundHttpService.ctokens()
                .doOnSuccess(ctokenList -> {

                    ctokenList.getCtokenList().stream().forEach(ctoken -> {
                        details.addContent(new Label(ctoken.getSymbol()));
                        details.addContent(new Label(ctoken.getUnderlyingName()));
                        mainSectionLayout.add(details);

                        mainSectionTabLayout.add(new Label(ctoken.getName()));
                    });

                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();
    }
}
