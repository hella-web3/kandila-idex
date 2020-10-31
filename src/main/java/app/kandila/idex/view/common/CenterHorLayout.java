package app.kandila.idex.view.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class CenterHorLayout extends HorizontalLayout {
    private CenterHorLayout() {
        super();
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    private CenterHorLayout(Component ... components) {
        super(components);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
    }

    public static CenterHorLayout create() {
        return new CenterHorLayout();
    }

    public static CenterHorLayout create(Component ... components) {
        return new CenterHorLayout(components);
    }

    public CenterHorLayout withPadding() {
        setSpacing(true);
        setPadding(true);
        setMargin(true);

        return this;
    }
}
