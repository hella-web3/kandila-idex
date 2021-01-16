package app.kandila.idex.view.common;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class IconFactory {

    public static Icon getIcon(VaadinIcon icon, IconSize iconSize,String tooltipText) {
        final Icon customIcon = icon.create();
        customIcon.setSize(iconSize.size);
        customIcon.getElement().setAttribute("title", tooltipText);
        customIcon.addClassName("dialog-link");

        return customIcon;
    }

    public static IronIcon getIcon(FontAwesome.Solid icon, IconSize iconSize,String tooltipText) {
        final var customIcon = icon.create();
        customIcon.setSize(iconSize.size);
        customIcon.getElement().setAttribute("title", tooltipText);
        customIcon.addClassName("dialog-link");

        return customIcon;
    }

    public static IronIcon getIcon(FontAwesome.Solid icon, IconSize iconSize,String tooltipText, IconColor iconColor) {
        final var customIcon = icon.create();
        customIcon.setSize(iconSize.size);
        customIcon.getElement().setAttribute("title", tooltipText);
        customIcon.addClassName("dialog-link");
        customIcon.setColor(iconColor.color);

        return customIcon;
    }

    public enum IconSize {
        SMALL("1.25em");

        private String size;

        IconSize(String size) {
            this.size = size;
        }

        public String size() {
            return size;
        }
    }

    public enum IconColor {
        RED("#ff0000"),
        GREEN("#008000");

        private String color;

        IconColor(String color) {
            this.color = color;
        }

        public String color() {
            return color;
        }
    }
}
