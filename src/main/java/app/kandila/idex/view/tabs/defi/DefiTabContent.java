package app.kandila.idex.view.tabs.defi;

import app.kandila.idex.model.compound.Ctoken;
import app.kandila.idex.view.tabs.defi.compound.CompoundTabContentGrid;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.details.DetailsVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class DefiTabContent extends HorizontalLayout {
    private final Accordion defiAccordion = new Accordion();

    private DefiTabContent(Ctoken ctoken) {

        final var accordionContent1 = new HorizontalLayout();

        accordionContent1.setMaxWidth("1000px");
        defiAccordion.setWidthFull();

        final var grid = CompoundTabContentGrid.create(ctoken.getTokenAddress(), ctoken.getUnderlyingSymbol())
                .symbol(ctoken.getSymbol())
                .underlyingToken(ctoken.getUnderlyingName())
                .numberOfSuppliers(ctoken.getNumberOfSuppliers() + "")
                .numberOfBorrowers(ctoken.getNumberOfBorrowers() + "")
                .build();

        accordionContent1.setFlexGrow(1, grid);
        accordionContent1.add(grid);

        defiAccordion.add(String.format("%s Info", ctoken.getName()), accordionContent1)
                .addThemeVariants(DetailsVariant.REVERSE);

        add(defiAccordion);
    }

    public static DefiTabContent create(Ctoken ctoken) {
        return new DefiTabContent(ctoken);
    }
}
