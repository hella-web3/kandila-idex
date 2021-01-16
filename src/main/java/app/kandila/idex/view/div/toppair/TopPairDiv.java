package app.kandila.idex.view.div.toppair;

import app.kandila.idex.view.common.CenterHorLayout;
import app.kandila.idex.view.common.IconFactory;
import app.kandila.idex.view.common.NewTabAnchor;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import static app.kandila.idex.view.common.IconFactory.getIcon;
import static java.lang.String.format;

public class TopPairDiv extends Div {
    private HorizontalLayout priceData;

    private HorizontalLayout volumeRow;

    private HorizontalLayout tradesRow;

    private HorizontalLayout actionsRow;

    private Label market;

    private IronIcon deltaIcon;

    private Label price;

    public TopPairDiv() {
        super();

        priceData = new HorizontalLayout();
        priceData.setMargin(true);

        setClassName("basic-panel");

        market = new Label("ETH");

        deltaIcon = getIcon(FontAwesome.Solid.CHEVRON_UP,
                IconFactory.IconSize.SMALL,
                "Price Increased",
                IconFactory.IconColor.GREEN);

        price = new Label("$1.23");
        this.price.setClassName("delta-up");

        priceData.add(market);
        priceData.add(deltaIcon);
        priceData.add(price);

        volumeRow = new HorizontalLayout();
        volumeRow.setMargin(true);

        volumeRow.add(new Label("Volume: "), new Label("200,000"));

        tradesRow = new HorizontalLayout();
        tradesRow.setMargin(true);

        tradesRow.add(new Label("# of Trades: "), new Label("146"));

        actionsRow = CenterHorLayout.create().withPadding();
        final NewTabAnchor buyButton =
                NewTabAnchor.create(format("https://loopring.io/trade/%s", market.getText()), FontAwesome.Solid.SHOPPING_CART.create());
        buyButton.setTitle("Purchase " + market.getText());
        actionsRow.add(buyButton);

        add(priceData, volumeRow, tradesRow, actionsRow);
    }
}
