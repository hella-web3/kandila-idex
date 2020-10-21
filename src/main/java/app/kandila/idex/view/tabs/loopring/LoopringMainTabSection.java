package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.view.common.CenterVertLayout;
import app.kandila.idex.view.tabs.MainTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.VaadinService;

import java.util.function.BiConsumer;

public class LoopringMainTabSection extends MainTabSection {

    private ComboBox<String> loopringTokens = new ComboBox<>();

    private VerticalLayout currentChart = CenterVertLayout.create();

    private ButtonValueChange buttonValueChange;

    private BiConsumer<VaadinService, UI> showTickerButtonFunction;

    private LoopringMainTabSection(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        super();

        this.buttonValueChange = buttonValueChange;
        this.showTickerButtonFunction = showTickerButtonFunction;

        add(tickerLayout, currentChart);

        loopringTokens.setLabel("Loopring Markets");
        loopringTokens.addValueChangeListener(onChange ->
                buttonValueChange.buttonAction(VaadinService.getCurrent(), UI.getCurrent(), onChange.getValue())
        );

        add(createButton(), loopringTokens, loadingText, progressBar);
    }

    public static LoopringMainTabSection create(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        return new LoopringMainTabSection(buttonValueChange, showTickerButtonFunction);
    }

    public HorizontalLayout getTickerLayout() {
        return tickerLayout;
    }

    @Override
    protected Button createButton() {
        final var button = new Button("View Tokens");
        button.addClickListener(onClick -> showTickerButtonFunction.accept(VaadinService.getCurrent(), UI.getCurrent()));

        return button;
    }

    public void updateCurrentChart(VerticalLayout verticalLayout) {
        remove(currentChart);
        currentChart = verticalLayout;
        add(currentChart);
    }

    public ComboBox<String> getLoopringTokens() {
        return loopringTokens;
    }

    @FunctionalInterface
    public interface ButtonValueChange {
        void buttonAction(VaadinService vaadinService, UI ui, String value);
    }
}
