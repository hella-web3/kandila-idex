package app.kandila.idex.model.loopring;

/*
        {
            "market" : "LRC-USDT",
            "baseTokenId" : 2,
            "quoteTokenId" : 0,
            "precisionForPrice" : 6,
            "orderbookAggLevels" : 4,
            "enabled" : false
        }
 */
public class LoopringMarketData {
    private String market;
    private int baseTokenId;
    private int quoteTokenId;
    private int precisionForPrice;
    private int orderbookAggLevels;
    private boolean enabled;

    public String getMarket() {
        return market;
    }

    public LoopringMarketData setMarket(String market) {
        this.market = market;
        return this;
    }

    public int getBaseTokenId() {
        return baseTokenId;
    }

    public LoopringMarketData setBaseTokenId(int baseTokenId) {
        this.baseTokenId = baseTokenId;
        return this;
    }

    public int getQuoteTokenId() {
        return quoteTokenId;
    }

    public LoopringMarketData setQuoteTokenId(int quoteTokenId) {
        this.quoteTokenId = quoteTokenId;
        return this;
    }

    public int getPrecisionForPrice() {
        return precisionForPrice;
    }

    public LoopringMarketData setPrecisionForPrice(int precisionForPrice) {
        this.precisionForPrice = precisionForPrice;
        return this;
    }

    public int getOrderbookAggLevels() {
        return orderbookAggLevels;
    }

    public LoopringMarketData setOrderbookAggLevels(int orderbookAggLevels) {
        this.orderbookAggLevels = orderbookAggLevels;
        return this;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public LoopringMarketData setEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }
}
