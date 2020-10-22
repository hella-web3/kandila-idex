package app.kandila.idex.model.loopring;

import java.util.List;

public class LoopringExchange {

    private LoopringResultInfo resultInfo;

    private LoopringExchangeData data;

    public LoopringResultInfo getResultInfo() {
        return resultInfo;
    }

    public LoopringExchange setResultInfo(LoopringResultInfo resultInfo) {
        this.resultInfo = resultInfo;
        return this;
    }

    public LoopringExchangeData getData() {
        return data;
    }

    public LoopringExchange setData(LoopringExchangeData data) {
        this.data = data;
        return this;
    }
}
