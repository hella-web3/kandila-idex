package app.kandila.idex.view.menu;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Label;

public class NotificationMenu extends ContextMenu {
    private NotificationMenu(Component target) {
        setOpenOnClick(true);
        setTarget(target);

        addItem(NotificationEntry.create("10/21/2020", "Launched IDEX Info page"));
    }

    public static NotificationMenu create(Component target) {
        return new NotificationMenu(target);
    }
}
