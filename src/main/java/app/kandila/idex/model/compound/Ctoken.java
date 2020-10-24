package app.kandila.idex.model.compound;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/*
       {
            "borrow_cap": {
                "value": "0"
            },
            "borrow_rate": {
                "value": "0.024684808158376779824172228"
            },
            "cash": {
                "value": "288035.150030519546691124"
            },
            "collateral_factor": {
                "value": "0.40000000000000000"
            },
            "comp_borrow_apy": {
                "value": "0"
            },
            "comp_supply_apy": {
                "value": "0"
            },
            "exchange_rate": {
                "value": "0.020040659236751238"
            },
            "interest_rate_model_address": "0xbae04cbf96391086dc643e842b517734e214d698",
            "name": "Compound Augur",
            "number_of_borrowers": 166,
            "number_of_suppliers": 1449,
            "reserve_factor": {
                "value": "1.00000000000000000"
            },
            "reserves": {
                "value": "87.25567496867161915780000000"
            },
            "supply_rate": {
                "value": "0.000000000000000000000000000"
            },
            "symbol": "cREP",
            "token_address": "0x158079ee67fce2f58472a96584a73c7ab9ac95c1",
            "total_borrows": {
                "value": "4273.430279252061854768"
            },
            "total_supply": {
                "value": "14581422.75574037"
            },
            "underlying_address": "0x1985365e9f78359a9b6ad760e32412f4a445e862",
            "underlying_name": "Augur",
            "underlying_price": {
                "value": "0.032827395733649898"
            },
            "underlying_symbol": "REP"
        },
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Ctoken {
    private String name;

    @JsonProperty("number_of_borrowers")
    private int numberOfBorrowers;

    @JsonProperty("number_of_suppliers")
    private int numberOfSuppliers;

    private String symbol;

    @JsonProperty("token_address")
    private String tokenAddress;

    @JsonProperty("underlying_name")
    private String underlyingName;

    @JsonProperty("underlying_symbol")
    private String underlyingSymbol;

    @JsonProperty("borrow_cap")
    private CtokenValueWrapper borrowCap;

    @JsonProperty("comp_borrow_apy")
    private CtokenValueWrapper compBorrowApy;

    @JsonProperty("comp_supply_apy")
    private CtokenValueWrapper compSupplyApy;

    @JsonProperty("total_supply")
    private CtokenValueWrapper totalSupply;

    public String getName() {
        return name;
    }

    public Ctoken setName(String name) {
        this.name = name;
        return this;
    }

    public int getNumberOfBorrowers() {
        return numberOfBorrowers;
    }

    public Ctoken setNumberOfBorrowers(int numberOfBorrowers) {
        this.numberOfBorrowers = numberOfBorrowers;
        return this;
    }

    public int getNumberOfSuppliers() {
        return numberOfSuppliers;
    }

    public Ctoken setNumberOfSuppliers(int numberOfSuppliers) {
        this.numberOfSuppliers = numberOfSuppliers;
        return this;
    }

    public String getSymbol() {
        return symbol;
    }

    public Ctoken setSymbol(String symbol) {
        this.symbol = symbol;
        return this;
    }

    public String getTokenAddress() {
        return tokenAddress;
    }

    public Ctoken setTokenAddress(String tokenAddress) {
        this.tokenAddress = tokenAddress;
        return this;
    }

    public String getUnderlyingName() {
        return underlyingName;
    }

    public Ctoken setUnderlyingName(String underlyingName) {
        this.underlyingName = underlyingName;
        return this;
    }

    public String getUnderlyingSymbol() {
        return underlyingSymbol;
    }

    public Ctoken setUnderlyingSymbol(String underlyingSymbol) {
        this.underlyingSymbol = underlyingSymbol;
        return this;
    }

    public CtokenValueWrapper getBorrowCap() {
        return borrowCap;
    }

    public Ctoken setBorrowCap(CtokenValueWrapper borrowCap) {
        this.borrowCap = borrowCap;
        return this;
    }

    public CtokenValueWrapper getCompBorrowApy() {
        return compBorrowApy;
    }

    public Ctoken setCompBorrowApy(CtokenValueWrapper compBorrowApy) {
        this.compBorrowApy = compBorrowApy;
        return this;
    }

    public CtokenValueWrapper getCompSupplyApy() {
        return compSupplyApy;
    }

    public Ctoken setCompSupplyApy(CtokenValueWrapper compSupplyApy) {
        this.compSupplyApy = compSupplyApy;
        return this;
    }

    public CtokenValueWrapper getTotalSupply() {
        return totalSupply;
    }

    public Ctoken setTotalSupply(CtokenValueWrapper totalSupply) {
        this.totalSupply = totalSupply;
        return this;
    }
}
