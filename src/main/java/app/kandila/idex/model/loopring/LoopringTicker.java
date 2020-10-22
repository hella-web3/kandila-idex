package app.kandila.idex.model.loopring;

import java.util.List;

public class LoopringTicker {
    private LoopringResultInfo resultInfo;

    private List<LoopringTickerData> data;

    public LoopringResultInfo getResultInfo() {
        return resultInfo;
    }

    public LoopringTicker setResultInfo(LoopringResultInfo resultInfo) {
        this.resultInfo = resultInfo;
        return this;
    }

    public List<LoopringTickerData> getData() {
        return data;
    }

    public LoopringTicker setData(List<LoopringTickerData> data) {
        this.data = data;
        return this;
    }
}
