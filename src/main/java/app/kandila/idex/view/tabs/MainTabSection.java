package app.kandila.idex.view.tabs;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class MainTabSection extends VerticalLayout {
    public MainTabSection() {
        super();

        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setAlignSelf(Alignment.CENTER);
        setSpacing(true);
        setPadding(true);
        setMargin(true);
        setWidthFull();
        setHeightFull();
    }

    protected abstract Button createButton();
}
