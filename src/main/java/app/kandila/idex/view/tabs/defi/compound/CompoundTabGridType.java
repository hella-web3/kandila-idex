package app.kandila.idex.view.tabs.defi.compound;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.IronIcon;

public class CompoundTabGridType {

    private IronIcon icon;

    private String label;

    private Component value;

    private Component extraInfo = new Label("");

    private CompoundTabGridType() {
    }

    public static CompoundTabGridType create() {
        return new CompoundTabGridType();
    }

    public IronIcon getIcon() {
        return icon;
    }

    public CompoundTabGridType setIcon(IronIcon icon) {
        this.icon = icon;
        return this;
    }

    public String getLabel() {
        return label;
    }

    public CompoundTabGridType setLabel(String label) {
        this.label = label;
        return this;
    }

    public Component getValue() {
        return value;
    }

    public CompoundTabGridType setValue(Component value) {
        this.value = value;
        return this;
    }

    public Component getExtraInfo() {
        return extraInfo;
    }

    public CompoundTabGridType setExtraInfo(Component extraInfo) {
        this.extraInfo = extraInfo;
        return this;
    }
}
