package app.kandila.idex.view.div.priceblock;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.div.DeltaDirection;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class PriceBlock extends Div {
    private final HorizontalLayout headerBlock = CenterHorLayout.create();

    private final VerticalLayout priceBlock = CenterVertLayout.create();

    private final HorizontalLayout deltaLine = CenterHorLayout.create();

    private HorizontalLayout controlsLine = CenterHorLayout.create();

    private Label label;

    private Label price;

    private Label delta;

    private Icon deltaIcon;

    private String open;

    private String close;

    private String high;

    private String low;

    private String time;

    private DeltaDirection deltaDirection;

    public PriceBlock() {
        super();
    }

    public HorizontalLayout getHeaderBlock() {
        return headerBlock;
    }

    public VerticalLayout getPriceBlock() {
        return priceBlock;
    }

    public HorizontalLayout getDeltaLine() {
        return deltaLine;
    }

    public HorizontalLayout getControlsLine() {
        return controlsLine;
    }

    public PriceBlock setControlsLine(HorizontalLayout controlsLine) {
        this.controlsLine = controlsLine;
        return this;
    }

    public Label getLabel() {
        return label;
    }

    public PriceBlock setLabel(Label label) {
        this.label = label;
        return this;
    }

    public Label getPrice() {
        return price;
    }

    public PriceBlock setPrice(Label price) {
        this.price = price;
        return this;
    }

    public Label getDelta() {
        return delta;
    }

    public PriceBlock setDelta(Label delta) {
        this.delta = delta;
        return this;
    }

    public Icon getDeltaIcon() {
        return deltaIcon;
    }

    public PriceBlock setDeltaIcon(Icon deltaIcon) {
        this.deltaIcon = deltaIcon;
        return this;
    }

    public String getOpen() {
        return open;
    }

    public PriceBlock setOpen(String open) {
        this.open = open;
        return this;
    }

    public String getClose() {
        return close;
    }

    public PriceBlock setClose(String close) {
        this.close = close;
        return this;
    }

    public String getHigh() {
        return high;
    }

    public PriceBlock setHigh(String high) {
        this.high = high;
        return this;
    }

    public String getLow() {
        return low;
    }

    public PriceBlock setLow(String low) {
        this.low = low;
        return this;
    }

    public String getTime() {
        return time;
    }

    public PriceBlock setTime(String time) {
        this.time = time;
        return this;
    }

    public DeltaDirection getDeltaDirection() {
        return deltaDirection;
    }

    public PriceBlock setDeltaDirection(DeltaDirection deltaDirection) {
        this.deltaDirection = deltaDirection;
        return this;
    }
}
