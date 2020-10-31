package app.kandila.idex.view.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class CenterVertLayout extends VerticalLayout {

    protected CenterVertLayout() {
        super();
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignSelf(FlexComponent.Alignment.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    protected CenterVertLayout(Component... components) {
        super(components);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignSelf(FlexComponent.Alignment.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    public static CenterVertLayout create() {
        return new CenterVertLayout();
    }

    public static CenterVertLayout create(Component... components) {
        return new CenterVertLayout(components);
    }

    public CenterVertLayout withPadding() {
        setSpacing(true);
        setPadding(true);
        setMargin(true);

        return this;
    }
}
