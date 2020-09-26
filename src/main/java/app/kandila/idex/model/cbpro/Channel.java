package app.kandila.idex.model.cbpro;

/*
{ "name": "heartbeat", "product_ids": ["ETH-EUR"] }
 */
public class Channel {
    private String name;
    private String[] productIds;

    public String getName() {
        return name;
    }

    public Channel setName(String name) {
        this.name = name;
        return this;
    }

    public String[] getProductIds() {
        return productIds;
    }

    public Channel setProductIds(String[] productIds) {
        this.productIds = productIds;
        return this;
    }
}
