package app.kandila.idex.view.common;

import com.vaadin.componentfactory.Tooltip;
import com.vaadin.componentfactory.TooltipAlignment;
import com.vaadin.componentfactory.TooltipPosition;
import com.vaadin.flow.component.Component;

public class BottomTooltip extends Tooltip {

    private BottomTooltip(Component component, String toolTipText) {
        super(component, TooltipPosition.BOTTOM, TooltipAlignment.BOTTOM);
        add(toolTipText);
    }

    public static BottomTooltip create(Component component, String toolTipText) {
        return new BottomTooltip(component, toolTipText);
    }
}
