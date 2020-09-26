package app.kandila.idex.model.cbpro;

/*
{
    "type": "error",
    "message": "error message",
}
 */
public class WebsocketError {

    private String type;
    private String message;

    public String getType() {
        return type;
    }

    public WebsocketError setType(String type) {
        this.type = type;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public WebsocketError setMessage(String message) {
        this.message = message;
        return this;
    }
}
