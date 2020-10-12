package app.kandila.idex.view.common;

import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CenterHorLayout extends HorizontalLayout {
    private CenterHorLayout() {
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
    }

    public static CenterHorLayout create() {
        return new CenterHorLayout();
    }
}
