package app.kandila.idex.model.loopring;

import java.util.List;

/*
{
    "resultInfo" : {
        "code" : 0,
        "message" : "SUCCESS"
    },
    "data" : [
        {
            "market" : "LRC-USDT",
            "baseTokenId" : 2,
            "quoteTokenId" : 0,
            "precisionForPrice" : 6,
            "orderbookAggLevels" : 4,
            "enabled" : false
        }
    ]
}
 */
public class LoopringMarket {

    private LoopringResultInfo resultInfo;

    private List<LoopringMarketData> data;

    public LoopringResultInfo getResultInfo() {
        return resultInfo;
    }

    public LoopringMarket setResultInfo(LoopringResultInfo resultInfo) {
        this.resultInfo = resultInfo;
        return this;
    }

    public List<LoopringMarketData> getData() {
        return data;
    }

    public LoopringMarket setData(List<LoopringMarketData> data) {
        this.data = data;
        return this;
    }
}
