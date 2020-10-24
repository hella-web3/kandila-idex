package app.kandila.idex.model.compound;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CtokenResponse {

    @JsonProperty("cToken")
    private List<Ctoken> ctokenList;

    public List<Ctoken> getCtokenList() {
        return ctokenList;
    }

    public CtokenResponse setCtokenList(List<Ctoken> ctokenList) {
        this.ctokenList = ctokenList;
        return this;
    }
}
