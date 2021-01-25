package app.kandila.idex.convert;

import app.kandila.idex.model.idex.rest.Ticker;
import app.kandila.idex.model.idex.rest.Trade;
import app.kandila.idex.view.div.priceblock.PriceBlock;
import com.vaadin.flow.component.UI;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.core.convert.converter.Converter;

import java.util.List;

public class IdexTickerToPriceBlock implements Converter<Ticker, PriceBlock> {

    @Override
    public PriceBlock convert(Ticker ticker) {


/*                .setVaadinService(vaadinService)
                .setCurrentUI(currentUI)
                .setTradesFlux(tradesFlux)
                .setExtractPriceSeriesFunction(extractPriceSeriesFunction)
                .setExtractTimesFunction(extractTimesFunction);*/

        return null;
    }

    public PriceBlock convert(Ticker ticker, Animator animator, UI currentUI) {

        final PriceBlock.PriceBlockBuilder<List<Trade>> priceBlock = PriceBlock
                .builder(currentUI, ticker.getOpen(), ticker.getClose())
                .setLabel(ticker.getMarket())
                .setPrice(ticker.getClose())
                .setDelta(ticker.getPercentChange())
                .setHigh(ticker.getHigh())
                .setLow(ticker.getLow());

        return null;
    }
}
