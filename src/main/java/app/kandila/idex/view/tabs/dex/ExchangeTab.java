package app.kandila.idex.view.tabs.dex;

import app.kandila.idex.view.common.CenterHorLayout;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ExchangeTab<T> extends SplitLayout {

    private MainTabSection mainTabSection;

    private SideTabSection sideTabSection;

    private Consumer<Mono<T>> setMarketsDropdownFunction;

    private BiConsumer<MainTabSection, T> mainTabSectionFunction;

    private Mono<T> marketMono;

    private ExchangeTab(MainTabSection mainTabSection, SideTabSection sideTabSection,
                        BiConsumer<MainTabSection, T> mainTabSectionFunction,
                        Mono<T> marketMono) {
        super();

        this.marketMono = marketMono;
        this.mainTabSectionFunction = mainTabSectionFunction;

        this.setMarketsDropdownFunction = marketMonoParam -> marketMonoParam
                .doOnSuccess(market -> {
                    this.mainTabSectionFunction.accept(mainTabSection, market);
                    Optional.ofNullable(UI.getCurrent()).ifPresent(ui -> ui.push());
                }).log().subscribe();

        this.mainTabSection = mainTabSection;
        this.sideTabSection = sideTabSection;
        sideTabSection.setClassName("sidebar-section");

        setOrientation(Orientation.HORIZONTAL);
        setWidthFull();

        addToPrimary(mainTabSection);
        addToSecondary(CenterHorLayout.create(new Label("Details")), sideTabSection);
        setSecondaryStyle("maxWidth", "90px");
        setSecondaryStyle("background-color", "#f9f9f9");

    }

    public static <T> ExchangeTab create(MainTabSection mainTabSection, SideTabSection sideTabSection,
                                         BiConsumer<MainTabSection, T> populateMarketsComboBoxFunction,
                                         Mono<T> marketMono) {
        return new ExchangeTab(mainTabSection, sideTabSection, populateMarketsComboBoxFunction, marketMono);
    }

    public static String getISOString(long l) {
        return Instant.ofEpochMilli(l).toString();
    }

    public void setMarketsDropdownFunction() {
        setMarketsDropdownFunction.accept(marketMono);
    }
}
