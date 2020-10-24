package app.kandila.idex.model.loopring;

import java.util.List;

public class LoopringCandle {
    private LoopringResultInfo resultInfo;

    private List<LoopringCandleData> data;

    public LoopringResultInfo getResultInfo() {
        return resultInfo;
    }

    public LoopringCandle setResultInfo(LoopringResultInfo resultInfo) {
        this.resultInfo = resultInfo;
        return this;
    }

    public List<LoopringCandleData> getData() {
        return data;
    }

    public LoopringCandle setData(List<LoopringCandleData> data) {
        this.data = data;
        return this;
    }
}
