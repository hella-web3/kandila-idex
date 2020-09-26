package app.kandila.idex.model.cbpro;

/*
{
    "type": "subscribe",
    "channels": [{ "name": "heartbeat", "product_ids": ["ETH-EUR"] }]
}
 */
public class Request {
    private String type;

    private Channel[] channels;

    public String getType() {
        return type;
    }

    public Request setType(String type) {
        this.type = type;
        return this;
    }

    public Channel[] getChannels() {
        return channels;
    }

    public Request setChannels(Channel[] channels) {
        this.channels = channels;
        return this;
    }
}
