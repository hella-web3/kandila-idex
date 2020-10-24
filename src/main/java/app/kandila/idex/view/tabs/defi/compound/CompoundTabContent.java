package app.kandila.idex.view.tabs.defi.compound;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.io.FileNotFoundException;

import static app.kandila.idex.view.common.CryptoIconFactory.getCryptoIcon;
import static java.lang.String.format;

public class CompoundTabContent extends VerticalLayout {
    private HorizontalLayout symbol;

    private HorizontalLayout tokenAddress;

    private HorizontalLayout underlyingToken;

    private HorizontalLayout numberOfSuppliers;

    private HorizontalLayout numberOfBorrowers;

    private CompoundTabContent() {
    }

    public static CompoundTabContent create() {
        return new CompoundTabContent();
    }

    public HorizontalLayout getSymbol() {
        return symbol;
    }

    public CompoundTabContent symbol(String symbol) {
        this.symbol = new HorizontalLayout(FontAwesome.Solid.SEARCH_DOLLAR.create(), new Label("Symbol"), new Label(symbol));
        add(this.symbol);
        return this;
    }

    public HorizontalLayout getTokenAddress() {
        return tokenAddress;
    }

    public CompoundTabContent tokenAddress(String tokenAddress) {
        this.tokenAddress = new HorizontalLayout(FontAwesome.Brands.ETHEREUM.create(), new Label("Token Address"), new Label(tokenAddress));
        add(this.tokenAddress);
        return this;
    }

    public HorizontalLayout getUnderlyingToken() {
        return underlyingToken;
    }

    public CompoundTabContent underlyingToken(String underlyingName, String underlyingSymbol) {
        try {
            this.underlyingToken = new HorizontalLayout(getCryptoIcon(underlyingSymbol),
                    new Label("Underlying Token"),
                    new Label(format("%s (%s)", underlyingName, underlyingSymbol)));
        } catch (FileNotFoundException e) {
            return this;
        }
        add(this.underlyingToken);
        return this;
    }

    public HorizontalLayout getNumberOfSuppliers() {
        return numberOfSuppliers;
    }

    public CompoundTabContent numberOfSuppliers(String numberOfSuppliers) {
        this.numberOfSuppliers = new HorizontalLayout(FontAwesome.Solid.CHART_LINE.create(),
                new Label("# of Suppliers"),
                new Label(numberOfSuppliers));
        add(this.numberOfSuppliers);
        return this;
    }

    public HorizontalLayout getNumberOfBorrowers() {
        return numberOfBorrowers;
    }

    public CompoundTabContent numberOfBorrowers(String numberOfBorrowers) {
        this.numberOfBorrowers = new HorizontalLayout(FontAwesome.Solid.CHART_LINE.create(),
                new Label("# of Borrowers"),
                new Label(numberOfBorrowers));
        add(this.numberOfBorrowers);
        return this;
    }
}
