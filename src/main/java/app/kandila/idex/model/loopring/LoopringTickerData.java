package app.kandila.idex.model.loopring;

/*

 */
public class LoopringTickerData {
    private String tradingPairId;

    private String updateTimestamp;

    private String basetokenVolume;

    private String quoteTokenVolume;

    private String openPrice;

    private String highestPrice;

    private String lowestPrice;

    private String closingPrice;

    private String numberOfTrades;

    private String highestBidPrice;

    private String lowestAskPrice;

    public String getTradingPairId() {
        return tradingPairId;
    }

    public LoopringTickerData setTradingPairId(String tradingPairId) {
        this.tradingPairId = tradingPairId;
        return this;
    }

    public String getUpdateTimestamp() {
        return updateTimestamp;
    }

    public LoopringTickerData setUpdateTimestamp(String updateTimestamp) {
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
