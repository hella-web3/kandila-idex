package app.kandila.idex.view.tabs.defi;

import app.kandila.idex.model.compound.Ctoken;
import app.kandila.idex.view.tabs.defi.compound.CompoundTabContent;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.details.DetailsVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class DefiTabContent extends HorizontalLayout {
    Accordion defiAccordion = new Accordion();

    private DefiTabContent(Ctoken ctoken) {

        final var accordionContent1 = new HorizontalLayout();

        accordionContent1.add(
                CompoundTabContent.create()
                        .symbol(ctoken.getSymbol())
                        .tokenAddress(ctoken.getTokenAddress())
                        .underlyingToken(ctoken.getUnderlyingName(), ctoken.getUnderlyingSymbol())
                        .numberOfSuppliers(ctoken.getNumberOfSuppliers() + "")
                        .numberOfBorrowers(ctoken.getNumberOfBorrowers() + "")
        );

        defiAccordion.add("CToken Info", accordionContent1)
                .addThemeVariants(DetailsVariant.SMALL);

        add(defiAccordion);
    }

    public static DefiTabContent create(Ctoken ctoken) {
        return new DefiTabContent(ctoken);
    }
}
