package app.kandila.idex.view.common;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DialogWithControls extends Dialog {
    private DialogWithControls(Component... components) {
        super();

        final var controlsLayout = new HorizontalLayout();
        final var dialogLayout = new VerticalLayout();

        final var closeDialogIcon =
                FontAwesome.Solid.WINDOW_CLOSE.create();
        closeDialogIcon.addClickListener(onClick -> this.close());
        closeDialogIcon.setClassName("context-menu");

        controlsLayout.add(closeDialogIcon);
        controlsLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        controlsLayout.setAlignItems(FlexComponent.Alignment.END);
        controlsLayout.setClassName("dialog-controls");

        add(controlsLayout);
        
        dialogLayout.add(components);
        add(dialogLayout);
    }

    public static DialogWithControls create(Component... components) {
        return new DialogWithControls(components);
    }
}
