package app.kandila.idex.view.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.IronIcon;

public class NewTabAnchor extends Anchor {
    private NewTabAnchor(String href, Component... components) {

        super(href, components);
        setTarget("_blank");
    }

    public static NewTabAnchor create(String href, Component... components) {
        return new NewTabAnchor(href, components);
    }

    public static NewTabAnchor create(String href, IronIcon icon) {
        icon.setClassName("external-link");
        return new NewTabAnchor(href, icon);
    }

    public static NewTabAnchor create(String href, Image image) {
        image.setClassName("external-link");
        return new NewTabAnchor(href, image);
    }

    public void setTitle(String title) {
        getElement().setAttribute("title", title);
    }
}
