package app.kandila.idex.view.common;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Anchor;

public class NewTabAnchor extends Anchor {
    private NewTabAnchor(String href, Component... components) {

        super(href, components);
        setTarget("_blank");
    }

    public static NewTabAnchor create(String href, Component... components) {
        return new NewTabAnchor(href, components);
    }
}
