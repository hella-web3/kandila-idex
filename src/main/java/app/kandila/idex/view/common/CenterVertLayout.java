package app.kandila.idex.view.common;

import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CenterVertLayout extends VerticalLayout {
    private CenterVertLayout() {
        setMargin(true);
        setPadding(true);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignSelf(FlexComponent.Alignment.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    public static CenterVertLayout create() {
        return new CenterVertLayout();
    }
}
