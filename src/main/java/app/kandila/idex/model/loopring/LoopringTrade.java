package app.kandila.idex.model.loopring;

import java.util.List;

public class LoopringTrade {
    private LoopringResultInfo resultInfo;

    private List<LoopringTradeData> data;

    public LoopringResultInfo getResultInfo() {
        return resultInfo;
    }

    public LoopringTrade setResultInfo(LoopringResultInfo resultInfo) {
        this.resultInfo = resultInfo;
        return this;
    }

    public List<LoopringTradeData> getData() {
        return data;
    }

    public LoopringTrade setData(List<LoopringTradeData> data) {
        this.data = data;
        return this;
    }
}
