package app.kandila.idex.view.navbar;

import app.kandila.idex.view.menu.ProfileMenu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import static com.vaadin.flow.component.icon.VaadinIcon.BELL_O;
import static com.vaadin.flow.component.icon.VaadinIcon.USER;
import static com.vaadin.flow.component.icon.VaadinIcon.WALLET;

public class RightMenu extends HorizontalLayout {
    private RightMenu() {

        final var userMenuButton = new Button(USER.create());
        final ProfileMenu contextMenu = ProfileMenu.create();
        contextMenu.setTarget(userMenuButton);

        setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        setAlignItems(FlexComponent.Alignment.END);
        setPadding(true);
        setClassName("pull-right");
        add(new Button(BELL_O.create()), new Button(WALLET.create()), userMenuButton);
    }

    public static RightMenu create() {
        return new RightMenu();
    }
}
