package app.kandila.idex.model.idex.rest;

public class Asset {
    private String name;

    private String symbol;

    private String contractAddress;

    private int assetDecimals;

    private int exchangeDecimals;

    public String getName() {
        return name;
    }

    public Asset setName(String name) {
        this.name = name;
        return this;
    }

    public String getSymbol() {
        return symbol;
    }

    public Asset setSymbol(String symbol) {
        this.symbol = symbol;
        return this;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public Asset setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
        return this;
    }

    public int getAssetDecimals() {
        return assetDecimals;
    }

    public Asset setAssetDecimals(int assetDecimals) {
        this.assetDecimals = assetDecimals;
        return this;
    }

    public int getExchangeDecimals() {
        return exchangeDecimals;
    }

    public Asset setExchangeDecimals(int exchangeDecimals) {
        this.exchangeDecimals = exchangeDecimals;
        return this;
    }

    @Override
    public String toString() {
        return "Asset{" +
                "name='" + name + '\'' +
                ", symbol='" + symbol + '\'' +
                ", contractAddress='" + contractAddress + '\'' +
                ", assetDecimals=" + assetDecimals +
                ", exchangeDecimals=" + exchangeDecimals +
                '}';
    }
}
