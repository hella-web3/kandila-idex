package app.kandila.idex.view.menu;

import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Label;

public class ProfileMenu extends ContextMenu {
    private ProfileMenu() {
        setOpenOnClick(true);

        final var message = new Label("-");

        addItem("Profile",
                e -> message.setText("Clicked on the first item"));

        addItem("Settings",
                e -> message.setText("Clicked on the second item"));
    }

    public static ProfileMenu create() {
        return new ProfileMenu();
    }
}
