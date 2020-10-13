package app.kandila.idex.view.common;

import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CenterVertLayout extends VerticalLayout {
    protected CenterVertLayout() {
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignSelf(FlexComponent.Alignment.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    public static CenterVertLayout create() {
        return new CenterVertLayout();
    }

    public CenterVertLayout withPadding() {
        setSpacing(true);
        setPadding(true);
        setMargin(true);

        return this;
    }
}
