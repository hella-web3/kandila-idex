package app.kandila.idex.model.idex.rest;

import app.kandila.idex.model.ui.wrapper.UiWrapper;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinService;

import java.util.function.Supplier;

public class Ticker implements UiWrapper {
    private String market;

    private long time;

    private String open;

    private String high;

    private String low;

    private String close;

    private String closeQuantity;

    private String baseVolume;

    private String quoteVolume;

    private String percentChange;

    private int numTrades;

    private String ask;

    private String bid;

    private int sequence;

    private Supplier<UI> currentUi;

    private Supplier<VaadinService> vaadinService;

    public Ticker() {
    }

    public void setCurrentUi(Supplier<UI> currentUi) {
        this.currentUi = currentUi;
    }

    public void setVaadinService(Supplier<VaadinService> vaadinService) {
        this.vaadinService = vaadinService;
    }

    @Override
    public Supplier<UI> currentUi() {
        return currentUi;
    }

    @Override
    public Supplier<VaadinService> vaadinService() {
        return vaadinService;
    }

    public String getMarket() {
        return market;
    }

    public Ticker setMarket(String market) {
        this.market = market;
        return this;
    }

    public long getTime() {
        return time;
    }

    public Ticker setTime(long time) {
        this.time = time;
        return this;
    }

    public String getOpen() {
        return open;
    }

    public Ticker setOpen(String open) {
        this.open = open;
        return this;
    }

    public String getHigh() {
        return high;
    }

    public Ticker setHigh(String high) {
        this.high = high;
        return this;
    }

    public String getLow() {
        return low;
    }

    public Ticker setLow(String low) {
        this.low = low;
        return this;
    }

    public String getClose() {
        return close;
    }

    public Ticker setClose(String close) {
        this.close = close;
        return this;
    }

    public String getCloseQuantity() {
        return closeQuantity;
    }

    public Ticker setCloseQuantity(String closeQuantity) {
        this.closeQuantity = closeQuantity;
        return this;
    }

    public String getBaseVolume() {
        return baseVolume;
    }

    public Ticker setBaseVolume(String baseVolume) {
        this.baseVolume = baseVolume;
        return this;
    }

    public String getQuoteVolume() {
        return quoteVolume;
    }

    public Ticker setQuoteVolume(String quoteVolume) {
        this.quoteVolume = quoteVolume;
        return this;
    }

    public String getPercentChange() {
        return percentChange;
    }

    public Ticker setPercentChange(String percentChange) {
        this.percentChange = percentChange;
        return this;
    }

    public int getNumTrades() {
        return numTrades;
    }

    public Ticker setNumTrades(int numTrades) {
        this.numTrades = numTrades;
        return this;
    }

    public String getAsk() {
        return ask;
    }

    public Ticker setAsk(String ask) {
        this.ask = ask;
        return this;
    }

    public String getBid() {
        return bid;
    }

    public Ticker setBid(String bid) {
        this.bid = bid;
        return this;
    }

    public int getSequence() {
        return sequence;
    }

    public Ticker setSequence(int sequence) {
        this.sequence = sequence;
        return this;
    }
}
