package app.kandila.idex.model.idex.rest;

import java.util.UUID;

/*
        "fillId": "08a26ebb-3999-3831-937a-2fc66980c840",
        "price": "0.00969048",
        "quantity": "19.79392400",
        "quoteQuantity": "0.19181262",
        "time": 1607166188963,
        "makerSide": "buy",
        "sequence": 8030
 */
public class Trade {
    private UUID fillId;

    private String price;

    private String quantity;

    private String quoteQuantity;

    private Long time;

    private String makerSide;

    private String sequence;

    public UUID getFillId() {
        return fillId;
    }

    public Trade setFillId(UUID fillId) {
        this.fillId = fillId;
        return this;
    }

    public String getPrice() {
        return price;
    }

    public Trade setPrice(String price) {
        this.price = price;
        return this;
    }

    public String getQuantity() {
        return quantity;
    }

    public Trade setQuantity(String quantity) {
        this.quantity = quantity;
        return this;
    }

    public String getQuoteQuantity() {
        return quoteQuantity;
    }

    public Trade setQuoteQuantity(String quoteQuantity) {
        this.quoteQuantity = quoteQuantity;
        return this;
    }

    public Long getTime() {
        return time;
    }

    public Trade setTime(Long time) {
        this.time = time;
        return this;
    }

    public String getMakerSide() {
        return makerSide;
    }

    public Trade setMakerSide(String makerSide) {
        this.makerSide = makerSide;
        return this;
    }

    public String getSequence() {
        return sequence;
    }

    public Trade setSequence(String sequence) {
        this.sequence = sequence;
        return this;
    }
}
