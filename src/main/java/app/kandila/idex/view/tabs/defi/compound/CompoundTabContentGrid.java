package app.kandila.idex.view.tabs.defi.compound;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Label;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import static app.kandila.idex.view.common.CryptoIconFactory.getCryptoIcon;
import static java.lang.String.format;

public class CompoundTabContentGrid extends Grid<CompoundTabGridType> {
    private final List<CompoundTabGridType> rows = new ArrayList<>();

    private String tokenAddressString;

    private String underlyingSymbolString;

    private CompoundTabContentGrid(String tokenAddress, String underlyingSymbol) {
        super();
        this.tokenAddressString = tokenAddress;
        this.underlyingSymbolString = underlyingSymbol;
    }

    public static CompoundTabContentGrid create(String tokenAddress, String underlyingSymbol) {
        return new CompoundTabContentGrid(tokenAddress, underlyingSymbol);
    }

    public CompoundTabContentGrid symbol(String symbol) {

        final var contextMenu =
                CompoundTabContentContextMenu.create()
                        .addExternalLinkImgItem(format("https://etherscan.io/address/%s", this.tokenAddressString),
                                "logo-etherscan-32.png", "Etherscan link", "Etherscan info")
                        .addExternalLinkImgItem(format("https://compound.finance/markets/%s", this.underlyingSymbolString),
                                "compound-icon.png", "Compound link", "Compound details");

        rows.add(CompoundTabGridType.create()
                .setIcon(FontAwesome.Solid.SEARCH_DOLLAR.create())
                .setLabel("Symbol")
                .setValue(new Label(symbol))
                .setExtraInfo(contextMenu.icon()));

        rows.add(CompoundTabGridType.create()
                .setIcon(FontAwesome.Brands.ETHEREUM.create())
                .setLabel("Token Address")
                .setValue(new Label(this.tokenAddressString)));

        return this;
    }

    public CompoundTabContentGrid underlyingToken(String underlyingName) {

        final var row = CompoundTabGridType.create()
                .setIcon(FontAwesome.Solid.COINS.create())
                .setLabel("Underlying Token")
                .setValue(new Label(format("%s (%s)", underlyingName, this.underlyingSymbolString)));

        try {
            row.setExtraInfo(getCryptoIcon(this.underlyingSymbolString));
        } catch (FileNotFoundException e) { /*Do nothing*/ }

        rows.add(row);

        return this;
    }

    public CompoundTabContentGrid numberOfSuppliers(String numberOfSuppliers) {
        rows.add(CompoundTabGridType.create()
                .setIcon(FontAwesome.Solid.CHART_LINE.create())
                .setLabel("# of Suppliers")
                .setValue(new Label(numberOfSuppliers)));

        return this;
    }

    public CompoundTabContentGrid numberOfBorrowers(String numberOfBorrowers) {
        rows.add(CompoundTabGridType.create()
                .setIcon(FontAwesome.Solid.CHART_BAR.create())
                .setLabel("# of Borrowers")
                .setValue(new Label(numberOfBorrowers)));
        return this;
    }

    public CompoundTabContentGrid build() {
        setItems(rows);

        addComponentColumn(CompoundTabGridType::getIcon).setAutoWidth(true).setFlexGrow(1);
        addColumn(CompoundTabGridType::getLabel).setAutoWidth(true).setFlexGrow(1);
        addComponentColumn(CompoundTabGridType::getValue).setAutoWidth(true).setFlexGrow(1);
        addComponentColumn(CompoundTabGridType::getExtraInfo).setAutoWidth(true).setFlexGrow(1);

        addThemeVariants(GridVariant.LUMO_NO_BORDER,
                GridVariant.LUMO_NO_ROW_BORDERS, GridVariant.LUMO_ROW_STRIPES);

        return this;
    }
}
