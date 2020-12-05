package app.kandila.idex.model.loopring;

/*
trade time, record id, buying and selling direction, volume, price, market and fees
 */
public class LoopringTradeData {
    private Long tradeTime;

    private String recordId;

    private String buyOrSell;

    private String volume;

    private String price;

    private String market;

    private String fees;

    public Long getTradeTime() {
        return tradeTime;
    }

    public LoopringTradeData setTradeTime(Long tradeTime) {
        this.tradeTime = tradeTime;
        return this;
    }

    public String getRecordId() {
        return recordId;
    }

    public LoopringTradeData setRecordId(String recordId) {
        this.recordId = recordId;
        return this;
    }

    public String getBuyOrSell() {
        return buyOrSell;
    }

    public LoopringTradeData setBuyOrSell(String buyOrSell) {
        this.buyOrSell = buyOrSell;
        return this;
    }

    public String getVolume() {
        return volume;
    }

    public LoopringTradeData setVolume(String volume) {
        this.volume = volume;
        return this;
    }

    public String getPrice() {
        return price;
    }

    public LoopringTradeData setPrice(String price) {
        this.price = price;
        return this;
    }

    public String getMarket() {
        return market;
    }

    public LoopringTradeData setMarket(String market) {
        this.market = market;
        return this;
    }

    public String getFees() {
        return fees;
    }

    public LoopringTradeData setFees(String fees) {
        this.fees = fees;
        return this;
    }
}
