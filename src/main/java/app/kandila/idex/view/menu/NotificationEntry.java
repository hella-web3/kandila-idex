package app.kandila.idex.view.menu;

import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class NotificationEntry extends Details {

    private final VerticalLayout verticalLayout = new VerticalLayout();

    private NotificationEntry(String date, String notification) {
        super();

        verticalLayout.add(new HorizontalLayout(FontAwesome.Solid.CALENDAR.create(), new Label(date)),
                new HorizontalLayout(FontAwesome.Solid.INFO.create(), new Label(notification))
        );

        setOpened(true);
        addContent(verticalLayout);
    }

    public static NotificationEntry create(String date, String notification) {
        return new NotificationEntry(date, notification);
    }
}
