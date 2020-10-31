package app.kandila.idex.view.tabs.dex.idex;

import app.kandila.idex.model.idex.rest.CandlesResponse;
import app.kandila.idex.model.idex.rest.Market;
import app.kandila.idex.service.idex.IdexHttpServiceImpl;
import app.kandila.idex.view.priceblock.PriceBlock;
import app.kandila.idex.view.tabs.dex.ExchangeInfoDetails;
import app.kandila.idex.view.tabs.dex.ExchangeTab;
import app.kandila.idex.view.tabs.dex.ExchangeTabFactory;
import app.kandila.idex.view.tabs.dex.MainTabSection;
import app.kandila.idex.view.tabs.dex.SideTabSection;
import com.github.appreciated.apexcharts.helper.Coordinate;
import com.github.appreciated.apexcharts.helper.Series;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.server.VaadinService;
import com.vaadin.flow.spring.annotation.SpringComponent;
import de.mekaso.vaadin.addon.compani.Animator;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

import static app.kandila.idex.view.tabs.dex.ExchangeTab.getISOString;
import static app.kandila.idex.view.tabs.dex.MainTabSection.setSpinner;

@SpringComponent
public class IdexExchangeTabFactory implements ExchangeTabFactory<List<Market>, CandlesResponse> {
    @Autowired
    private IdexHttpServiceImpl idexHttpService;

    private SideTabSection sideTabSection = IdexSideTabSection.create();

    private IdexMainTabSection mainTabSection = IdexMainTabSection.create(this::getCandlesAndBuildChart, this::addTicker);

    private BiConsumer<MainTabSection, List<Market>> mainTabSectionFunction;

    private ExchangeTab<List<Market>> exchangeTab;

    @Override
    public Series<Coordinate> convertCandlesDataToSeriesData(CandlesResponse candlesResponse) {
        return new Series<>(new Coordinate<>(getISOString(candlesResponse.getStart()),
                new BigDecimal(candlesResponse.getOpen()), new BigDecimal(candlesResponse.getHigh()),
                new BigDecimal(candlesResponse.getLow()), new BigDecimal(candlesResponse.getClose())));
    }

    @Override
    public ExchangeTab<List<Market>> create() {
        exchangeTab = ExchangeTab.create(mainTabSection, sideTabSection,
                mainTabSectionFunction, idexHttpService.allMarkets());

        exchangeTab.setMarketsDropdownFunction();
        return exchangeTab;
    }

    @Override
    public void afterPropertiesSet() {

        mainTabSectionFunction = (mainTabSectionVal, marketList) ->
                mainTabSection.tokenComboBox().setItems(marketList.stream().map(market -> market.getMarket()));

        showExchangeInfo();
    }

    @Override
    public void showExchangeInfo() {

        idexHttpService.exchange()
                .doOnSuccess(exchange -> {

                    final var exchangeInfoDetails = ExchangeInfoDetails.create()
                            .home("https://loopring.io/")
                            .clock(exchange.getServerTime() + "")
                            .address(exchange.getEthereumDepositContractAddress())
                            .price(exchange.getEthUsdPrice())
                            .gas(exchange.getGasPrice())
                            .makerFee(exchange.getMakerFeeRate())
                            .takerFee(exchange.getTakerFeeRate())
                            .makerTradeMin(exchange.getMakerTradeMinimum())
                            .volume(exchange.getVolume24hUsd())
                            .withdrawlMin(exchange.getWithdrawMinimum());

                    sideTabSection.getInfoLayout().add(exchangeInfoDetails);
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();
    }

    private void addTicker(VaadinService vaadinService, UI currentUI) {

        final Icon spinner = setSpinner(currentUI, mainTabSection);
        mainTabSection.clearDisplayArea();

        idexHttpService.marketsFlux()
                .delaySubscription(Duration.ofMillis(100))
                .delayElements(Duration.ofMillis(200))
                .limitRequest(10)
                .subscribe(market ->

                        idexHttpService.tickers(market.getMarket())
                                .filter(list -> !list.isEmpty())
                                .doOnSuccess(tickersResponses -> {
                                    UI.setCurrent(currentUI);
                                    VaadinService.setCurrent(vaadinService);

                                    final var ticker = tickersResponses.get(0);

                                    currentUI.access(() -> {

                                        final PriceBlock priceBlock = PriceBlock
                                                .builder(Animator.init(currentUI), ticker.getOpen(), ticker.getClose())
                                                .setLabel(ticker.getMarket())
                                                .setPrice(ticker.getClose())
                                                .setDelta(ticker.getPercentChange()).build();

                                        mainTabSection.removeFromTicker(spinner);
                                        mainTabSection.addToTicker(priceBlock);
                                        currentUI.push();
                                    });
                                }).log().subscribe()
                );
    }

    private void getCandlesAndBuildChart(VaadinService vaadinService, UI currentUI, String market) {

        buildCandleStickChart(idexHttpService.candles(market),
                vaadinService,
                currentUI,
                market,
                mainTabSection);
    }
}
