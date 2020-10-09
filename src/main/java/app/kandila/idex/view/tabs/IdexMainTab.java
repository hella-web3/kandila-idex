package app.kandila.idex.view.tabs;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class IdexMainTab extends VerticalLayout {
    Details candlesDetails;

    public IdexMainTab(ComboBox idexTokens, Button downloadChart) {

        candlesDetails = new Details();
        candlesDetails.setContent(downloadChart);
        candlesDetails.setOpened(true);

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
        setWidthFull();
        setHeightFull();

        add(idexTokens, candlesDetails);
    }
}
