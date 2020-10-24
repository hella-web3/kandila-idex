package app.kandila.idex.model.loopring;

public class LoopringCandleData {
    private String startTime;

    private String numberOfTransactions;

    private String openingPrice;

    private String closingPrice;

    private String highestPrice;

    private String lowestPrice;

    private String totalTransactionVolumeBaseToken;

    private String totalTransactionVolumeQuoteToken;

    public String getStartTime() {
        return startTime;
    }

    public LoopringCandleData setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getNumberOfTransactions() {
        return numberOfTransactions;
    }

    public LoopringCandleData setNumberOfTransactions(String numberOfTransactions) {
        this.numberOfTransactions = numberOfTransactions;
        return this;
    }

    public String getOpeningPrice() {
        return openingPrice;
    }

    public LoopringCandleData setOpeningPrice(String openingPrice) {
        this.openingPrice = openingPrice;
        return this;
    }

    public String getClosingPrice() {
        return closingPrice;
    }

    public LoopringCandleData setClosingPrice(String closingPrice) {
        this.closingPrice = closingPrice;
        return this;
    }

    public String getHighestPrice() {
        return highestPrice;
    }

    public LoopringCandleData setHighestPrice(String highestPrice) {
        this.highestPrice = highestPrice;
        return this;
    }

    public String getLowestPrice() {
        return lowestPrice;
    }

    public LoopringCandleData setLowestPrice(String lowestPrice) {
        this.lowestPrice = lowestPrice;
        return this;
    }

    public String getTotalTransactionVolumeBaseToken() {
        return totalTransactionVolumeBaseToken;
    }

    public LoopringCandleData setTotalTransactionVolumeBaseToken(String totalTransactionVolumeBaseToken) {
        this.totalTransactionVolumeBaseToken = totalTransactionVolumeBaseToken;
        return this;
    }

    public String getTotalTransactionVolumeQuoteToken() {
        return totalTransactionVolumeQuoteToken;
    }

    public LoopringCandleData setTotalTransactionVolumeQuoteToken(String totalTransactionVolumeQuoteToken) {
        this.totalTransactionVolumeQuoteToken = totalTransactionVolumeQuoteToken;
        return this;
    }
}
