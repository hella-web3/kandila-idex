package app.kandila.idex.view.tabs.dex;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class ExchangeInfoDetails extends VerticalLayout {
    private HorizontalLayout home;

    private HorizontalLayout clock;

    private HorizontalLayout address;

    private HorizontalLayout price;

    private HorizontalLayout gas;

    private HorizontalLayout makerFee;

    private HorizontalLayout takerFee;

    private HorizontalLayout makerTradeMin;

    private HorizontalLayout volume;

    private HorizontalLayout withdrawlMin;

    private ExchangeInfoDetails() {
        super();
    }

    public static ExchangeInfoDetails create() {
        return new ExchangeInfoDetails();
    }

    public HorizontalLayout getHome() {
        return home;
    }

    public ExchangeInfoDetails home(String home) {
        this.home = new HorizontalLayout(FontAwesome.Solid.HOME.create(), new Label(home));
        add(this.home);
        return this;
    }

    public HorizontalLayout getClock() {
        return clock;
    }

    public ExchangeInfoDetails clock(String clock) {
        this.clock = new HorizontalLayout(FontAwesome.Solid.CLOCK.create(), new Label(clock));
        add(this.clock);
        return this;
    }

    public HorizontalLayout getAddress() {
        return address;
    }

    public ExchangeInfoDetails address(String address) {
        this.address = new HorizontalLayout(FontAwesome.Brands.ETHEREUM.create(), new Label(address));
        add(this.address);
        return this;
    }

    public HorizontalLayout getPrice() {
        return price;
    }

    public ExchangeInfoDetails price(String price) {
        this.price = new HorizontalLayout(FontAwesome.Solid.DOLLAR_SIGN.create(), new Label(price));
        add(this.price);
        return this;
    }

    public HorizontalLayout getGas() {
        return gas;
    }

    public ExchangeInfoDetails gas(String gas) {
        this.gas = new HorizontalLayout(FontAwesome.Solid.GAS_PUMP.create(), new Label(gas));
        add(this.gas);
        return this;
    }

    public HorizontalLayout getMakerFee() {
        return makerFee;
    }

    public ExchangeInfoDetails makerFee(String makerFee) {
        this.makerFee = new HorizontalLayout(new Label("Maker Fee"), new Label(makerFee), FontAwesome.Solid.PERCENT.create());
        add(this.makerFee);
        return this;
    }

    public HorizontalLayout getTakerFee() {
        return takerFee;
    }

    public ExchangeInfoDetails takerFee(String takerFee) {
        this.takerFee = new HorizontalLayout(new Label("Taker Fee"), new Label(takerFee), FontAwesome.Solid.PERCENT.create());
        add(this.takerFee);
        return this;
    }

    public HorizontalLayout getMakerTradeMin() {
        return makerTradeMin;
    }

    public ExchangeInfoDetails makerTradeMin(String makerTradeMin) {
        this.makerTradeMin = new HorizontalLayout(new Label("Maker Trade Min"), new Label(makerTradeMin));
        add(this.makerTradeMin);
        return this;
    }

    public HorizontalLayout getVolume() {
        return volume;
    }

    public ExchangeInfoDetails volume(String volume) {
        this.volume = new HorizontalLayout(new Label("Volume"), new Label(volume));
        add(this.volume);
        return this;
    }

    public HorizontalLayout getWithdrawlMin() {
        return withdrawlMin;
    }

    public ExchangeInfoDetails withdrawlMin(String withdrawlMin) {
        this.withdrawlMin = new HorizontalLayout(new Label("Withdrawl Min"), new Label(withdrawlMin));
        add(this.withdrawlMin);
        return this;
    }
}
