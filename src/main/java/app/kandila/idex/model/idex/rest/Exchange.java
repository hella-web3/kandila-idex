package app.kandila.idex.model.idex.rest;

/*
{
    "timeZone": "UTC",
    "serverTime": 1603257233432,
    "ethereumDepositContractAddress": "0x027fE5A16e4857A90e232bCf77025405137C2fC4",
    "ethUsdPrice": "380.00",
    "gasPrice": 4,
    "volume24hUsd": "36128.54",
    "makerFeeRate": "0.001",
    "takerFeeRate": "0.002",
    "makerTradeMinimum": "0.15000000",
    "takerTradeMinimum": "0.05000000",
    "withdrawMinimum": "0.04000000"
}
 */
public class Exchange {
    String timeZone;

    long serverTime;

    String ethereumDepositContractAddress;

    String ethUsdPrice;

    String gasPrice;

    String volume24hUsd;

    String makerFeeRate;

    String takerFeeRate;

    String makerTradeMinimum;

    String takerTradeMinimum;

    String withdrawMinimum;

    public String getTimeZone() {
        return timeZone;
    }

    public Exchange setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }

    public long getServerTime() {
        return serverTime;
    }

    public Exchange setServerTime(long serverTime) {
        this.serverTime = serverTime;
        return this;
    }

    public String getEthereumDepositContractAddress() {
        return ethereumDepositContractAddress;
    }

    public Exchange setEthereumDepositContractAddress(String ethereumDepositContractAddress) {
        this.ethereumDepositContractAddress = ethereumDepositContractAddress;
        return this;
    }

    public String getEthUsdPrice() {
        return ethUsdPrice;
    }

    public Exchange setEthUsdPrice(String ethUsdPrice) {
        this.ethUsdPrice = ethUsdPrice;
        return this;
    }

    public String getGasPrice() {
        return gasPrice;
    }

    public Exchange setGasPrice(String gasPrice) {
        this.gasPrice = gasPrice;
        return this;
    }

    public String getVolume24hUsd() {
        return volume24hUsd;
    }

    public Exchange setVolume24hUsd(String volume24hUsd) {
        this.volume24hUsd = volume24hUsd;
        return this;
    }

    public String getMakerFeeRate() {
        return makerFeeRate;
    }

    public Exchange setMakerFeeRate(String makerFeeRate) {
        this.makerFeeRate = makerFeeRate;
        return this;
    }

    public String getTakerFeeRate() {
        return takerFeeRate;
    }

    public Exchange setTakerFeeRate(String takerFeeRate) {
        this.takerFeeRate = takerFeeRate;
        return this;
    }

    public String getMakerTradeMinimum() {
        return makerTradeMinimum;
    }

    public Exchange setMakerTradeMinimum(String makerTradeMinimum) {
        this.makerTradeMinimum = makerTradeMinimum;
        return this;
    }

    public String getTakerTradeMinimum() {
        return takerTradeMinimum;
    }

    public Exchange setTakerTradeMinimum(String takerTradeMinimum) {
        this.takerTradeMinimum = takerTradeMinimum;
        return this;
    }

    public String getWithdrawMinimum() {
        return withdrawMinimum;
    }

    public Exchange setWithdrawMinimum(String withdrawMinimum) {
        this.withdrawMinimum = withdrawMinimum;
        return this;
    }
}
