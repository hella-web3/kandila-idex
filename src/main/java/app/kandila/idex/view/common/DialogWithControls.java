package app.kandila.idex.view.common;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DialogWithControls extends Dialog {
    private DialogWithControls(String title, Component... components) {
        super();

        final var controlsLayout = new HorizontalLayout();
        final var dialogLayout = new VerticalLayout();

        final var closeDialogIcon = CustomIconFactory
                .getIcon(FontAwesome.Solid.WINDOW_CLOSE, CustomIconFactory.IconSize.SMALL, "Close Dialog");
        closeDialogIcon.addClickListener(onClick -> this.close());

        final var dialogTitle = new Label(title);
        dialogTitle.addClassName("dialog-title");

        closeDialogIcon.getElement().getStyle().set("margin-left", "auto");
        controlsLayout.add(dialogTitle, closeDialogIcon);

        dialogLayout.add(components);
        add(controlsLayout, new Hr(), dialogLayout);
    }

    public static DialogWithControls create(String title, Component... components) {
        return new DialogWithControls(title, components);
    }
}
