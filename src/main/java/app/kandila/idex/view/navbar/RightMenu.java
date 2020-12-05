package app.kandila.idex.view.navbar;

import app.kandila.idex.view.common.BottomTooltip;
import app.kandila.idex.view.menu.NotificationMenu;
import app.kandila.idex.view.menu.ProfileMenu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import static com.vaadin.flow.component.icon.VaadinIcon.BELL_O;
import static com.vaadin.flow.component.icon.VaadinIcon.USER;
import static com.vaadin.flow.component.icon.VaadinIcon.WALLET;

public class RightMenu extends HorizontalLayout {
    private RightMenu() {
        final ProfileMenu profileMenu;
        final NotificationMenu notificationMenu;

        final var userMenuButton = new Button(USER.create());
        final var notificationButton = new Button(BELL_O.create());
        final var walletButton = new Button(WALLET.create());
        walletButton.addThemeVariants(ButtonVariant.LUMO_CONTRAST);
        final var tooltip =
                BottomTooltip.create(walletButton, "Wallet integration is not available yet");
        final var profileTooltip =
                BottomTooltip.create(userMenuButton, "Sign-on and registration is not available yet");

        profileMenu = ProfileMenu.create(userMenuButton);
        notificationMenu = NotificationMenu.create(notificationButton);

        setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        setAlignItems(FlexComponent.Alignment.END);
        setPadding(true);
        setClassName("pull-right");

        add(notificationButton, walletButton, tooltip, userMenuButton, profileTooltip);
    }

    public static RightMenu create() {
        return new RightMenu();
    }
}
