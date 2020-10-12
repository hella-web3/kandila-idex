package app.kandila.idex.model.idex.rest;

public class Market {
    private String market;

    private String status;

    private String baseAsset;

    private int baseAssetPrecision;

    private String quoteAsset;

    private int quoteAssetPrecision;

        public Market() {
        }

        public String getMarket() {
                return market;
        }

        public Market setMarket(String market) {
                this.market = market;
                return this;
        }

        public String getStatus() {
                return status;
        }

        public Market setStatus(String status) {
                this.status = status;
                return this;
        }

        public String getBaseAsset() {
                return baseAsset;
        }

        public Market setBaseAsset(String baseAsset) {
                this.baseAsset = baseAsset;
                return this;
        }

        public int getBaseAssetPrecision() {
                return baseAssetPrecision;
        }

        public Market setBaseAssetPrecision(int baseAssetPrecision) {
                this.baseAssetPrecision = baseAssetPrecision;
                return this;
        }

        public String getQuoteAsset() {
                return quoteAsset;
        }

        public Market setQuoteAsset(String quoteAsset) {
                this.quoteAsset = quoteAsset;
                return this;
        }

        public int getQuoteAssetPrecision() {
                return quoteAssetPrecision;
        }

        public Market setQuoteAssetPrecision(int quoteAssetPrecision) {
                this.quoteAssetPrecision = quoteAssetPrecision;
                return this;
        }
}
