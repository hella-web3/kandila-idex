package app.kandila.idex.view.tabs.defi.compound;

import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class CompoundTabContentContextMenu extends ContextMenu {
    private final IronIcon icon = FontAwesome.Solid.CHEVRON_CIRCLE_DOWN.create();

    private CompoundTabContentContextMenu() {
        super();
        setTarget(icon);
        setOpenOnClick(true);
        icon.setClassName("context-menu");
    }

    public static CompoundTabContentContextMenu create() {
        return new CompoundTabContentContextMenu();
    }

    public CompoundTabContentContextMenu addExternalLinkImgItem(String href, String imgName, String alt, String label) {
        addItem(NewTabAnchor
                .create(href, new HorizontalLayout(
                        new Image(String.format("frontend/img/%s", imgName), alt),
                        new Label(label)))
        );

        return this;
    }

    public CompoundTabContentContextMenu addExternalLinkItem(String href, IronIcon icon, String label) {
        addItem(NewTabAnchor
                .create(href, new HorizontalLayout(
                        icon,
                        new Label(label)))
        );

        return this;
    }

    public IronIcon icon() {
        return icon;
    }
}
