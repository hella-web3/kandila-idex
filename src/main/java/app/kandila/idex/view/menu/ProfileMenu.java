package app.kandila.idex.view.menu;

import app.kandila.idex.view.common.DialogWithControls;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class ProfileMenu extends ContextMenu {
    private final Dialog dialog;

    private final ComponentEventListener<ClickEvent<MenuItem>> dialogEvent;

    private final HorizontalLayout profile;

    private final HorizontalLayout settings;

    private final HorizontalLayout register;

    private ProfileMenu(Component target) {
        setOpenOnClick(true);
        setTarget(target);

        final var dialogContent = new HorizontalLayout(FontAwesome.Solid.EXCLAMATION_CIRCLE.create(),
                new Text(" Profiles are currently disabled in alpha"));
        dialogContent.setSpacing(true);

        dialog = DialogWithControls.create("Profile Info", dialogContent);
        dialogEvent = event -> dialog.open();

        profile = new HorizontalLayout(FontAwesome.Solid.USER_CIRCLE.create(), new Label("Profile"));
        settings = new HorizontalLayout(FontAwesome.Solid.COG.create(), new Label("Settings"));
        register = new HorizontalLayout(FontAwesome.Solid.USER_PLUS.create(), new Label("Register for Account"));
        profile.setEnabled(false);
        settings.setEnabled(false);
        register.setEnabled(false);

        addItem(profile, dialogEvent);
        addItem(settings, dialogEvent);
        addItem(new Hr());
        addItem(register, dialogEvent);
    }

    public static ProfileMenu create(Component target) {
        return new ProfileMenu(target);
    }
}
