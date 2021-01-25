package app.kandila.idex.model.loopring;

import app.kandila.idex.model.ui.wrapper.UiWrapper;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinService;

import java.util.function.Supplier;

/*

 */
public class LoopringTickerData implements UiWrapper {
    private String tradingPairId;

    private Long updateTimestamp;

    private String basetokenVolume;

    private String quoteTokenVolume;

    private String openPrice;

    private String highestPrice;

    private String lowestPrice;

    private String closingPrice;

    private String numberOfTrades;

    private String highestBidPrice;

    private String lowestAskPrice;

    private Supplier<UI> currentUi;

    private Supplier<VaadinService> vaadinService;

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

    public String getTradingPairId() {
        return tradingPairId;
    }

    public LoopringTickerData setTradingPairId(String tradingPairId) {
        this.tradingPairId = tradingPairId;
        return this;
    }

    public Long getUpdateTimestamp() {
        return updateTimestamp;
    }

    public LoopringTickerData setUpdateTimestamp(Long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
        return this;
    }

    public String getBasetokenVolume() {
        return basetokenVolume;
    }

    public LoopringTickerData setBasetokenVolume(String basetokenVolume) {
        this.basetokenVolume = basetokenVolume;
        return this;
    }

    public String getQuoteTokenVolume() {
        return quoteTokenVolume;
    }

    public LoopringTickerData setQuoteTokenVolume(String quoteTokenVolume) {
        this.quoteTokenVolume = quoteTokenVolume;
        return this;
    }

    public String getOpenPrice() {
        return openPrice;
    }

    public LoopringTickerData setOpenPrice(String openPrice) {
        this.openPrice = openPrice;
        return this;
    }

    public String getHighestPrice() {
        return highestPrice;
    }

    public LoopringTickerData setHighestPrice(String highestPrice) {
        this.highestPrice = highestPrice;
        return this;
    }

    public String getLowestPrice() {
        return lowestPrice;
    }

    public LoopringTickerData setLowestPrice(String lowestPrice) {
        this.lowestPrice = lowestPrice;
        return this;
    }

    public String getClosingPrice() {
        return closingPrice;
    }

    public LoopringTickerData setClosingPrice(String closingPrice) {
        this.closingPrice = closingPrice;
        return this;
    }

    public String getNumberOfTrades() {
        return numberOfTrades;
    }

    public LoopringTickerData setNumberOfTrades(String numberOfTrades) {
        this.numberOfTrades = numberOfTrades;
        return this;
    }

    public String getHighestBidPrice() {
        return highestBidPrice;
    }

    public LoopringTickerData setHighestBidPrice(String highestBidPrice) {
        this.highestBidPrice = highestBidPrice;
        return this;
    }

    public String getLowestAskPrice() {
        return lowestAskPrice;
    }

    public LoopringTickerData setLowestAskPrice(String lowestAskPrice) {
        this.lowestAskPrice = lowestAskPrice;
        return this;
    }
}
