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

    private String tokenAddressString;

    private String underlyingSymbolString;

    private HorizontalLayout underlyingToken;

    private HorizontalLayout numberOfSuppliers;

    private HorizontalLayout numberOfBorrowers;

    private CompoundTabContent(String tokenAddress, String underlyingSymbol) {
        this.tokenAddressString = tokenAddress;
        this.underlyingSymbolString = underlyingSymbol;
    }

    public static CompoundTabContent create(String tokenAddress, String underlyingSymbol) {
        return new CompoundTabContent(tokenAddress, underlyingSymbol);
    }

    public HorizontalLayout getSymbol() {
        return symbol;
    }

    public CompoundTabContent symbol(String symbol) {

        final var contextMenu =
                CompoundTabContentContextMenu.create()
                        .addExternalLinkImgItem(format("https://etherscan.io/address/%s", this.tokenAddressString),
                                "logo-etherscan-32.png", "Etherscan link", "Etherscan info")
                        .addExternalLinkImgItem(format("https://compound.finance/markets/%s", this.underlyingSymbolString),
                                "compound-icon.png", "Compound link", "Compound details");

        this.symbol = new HorizontalLayout(
                FontAwesome.Solid.SEARCH_DOLLAR.create(),
                new Label("Symbol"),
                new Label(symbol),
                contextMenu.icon());
        add(this.symbol);

        this.tokenAddress = new HorizontalLayout(FontAwesome.Brands.ETHEREUM.create(),
                new Label("Token Address"),
                new Label(this.tokenAddressString));
        add(this.tokenAddress);

        return this;
    }

    public HorizontalLayout getTokenAddress() {
        return tokenAddress;
    }

    public HorizontalLayout getUnderlyingToken() {
        return underlyingToken;
    }

    public CompoundTabContent underlyingToken(String underlyingName) {
        this.underlyingToken = new HorizontalLayout(
                FontAwesome.Solid.COINS.create(),
                new Label("Underlying Token"),
                new Label(format("%s (%s)", underlyingName, this.underlyingSymbolString)));

        try {
            this.underlyingToken.add(getCryptoIcon(this.underlyingSymbolString));
        } catch (FileNotFoundException e) { /*Do nothing*/ }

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
        this.numberOfBorrowers = new HorizontalLayout(FontAwesome.Solid.CHART_BAR.create(),
                new Label("# of Borrowers"),
                new Label(numberOfBorrowers));
        add(this.numberOfBorrowers);
        return this;
    }
}
