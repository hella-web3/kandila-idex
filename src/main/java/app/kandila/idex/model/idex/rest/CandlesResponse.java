package app.kandila.idex.model.idex.rest;

/*
    {
        "start": 1590393000000,
        "open": "202.11928302",
        "high": "202.98100029",
        "low": "201.85600392",
        "close": "202.50192301",
        "volume": "39.22576247",
        "sequence": 848678
    }
 */
public class CandlesResponse {
    private Long start;

    private String open;

    private String high;

    private String low;

    private String close;

    private String volume;

    private Long sequence;

    public Long getStart() {
        return start;
    }

    public CandlesResponse setStart(Long start) {
        this.start = start;
        return this;
    }

    public String getOpen() {
        return open;
    }

    public CandlesResponse setOpen(String open) {
        this.open = open;
        return this;
    }

    public String getHigh() {
        return high;
    }

    public CandlesResponse setHigh(String high) {
        this.high = high;
        return this;
    }

    public String getLow() {
        return low;
    }

    public CandlesResponse setLow(String low) {
        this.low = low;
        return this;
    }

    public String getVolume() {
        return volume;
    }

    public CandlesResponse setVolume(String volume) {
        this.volume = volume;
        return this;
    }

    public Long getSequence() {
        return sequence;
    }

    public CandlesResponse setSequence(Long sequence) {
        this.sequence = sequence;
        return this;
    }

    public String getClose() {
        return close;
    }

    public CandlesResponse setClose(String close) {
        this.close = close;
        return this;
    }
}
