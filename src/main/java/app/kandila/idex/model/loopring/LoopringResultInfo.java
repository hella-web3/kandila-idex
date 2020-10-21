package app.kandila.idex.model.loopring;

/*
"resultInfo" : {
        "code" : 0,
        "message" : "SUCCESS"
    }
 */
public class LoopringResultInfo {
    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public LoopringResultInfo setCode(int code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public LoopringResultInfo setMessage(String message) {
        this.message = message;
        return this;
    }
}
