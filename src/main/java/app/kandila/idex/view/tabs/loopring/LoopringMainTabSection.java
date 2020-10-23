package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.view.tabs.MainTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.server.VaadinService;

import java.util.function.BiConsumer;

public class LoopringMainTabSection extends MainTabSection {
    private BiConsumer<VaadinService, UI> showTickerButtonFunction;

    private LoopringMainTabSection(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        super();

        this.buttonValueChange = buttonValueChange;
        this.showTickerButtonFunction = showTickerButtonFunction;

        tokensComboBox.setLabel("Loopring Markets");
        tokensComboBox.addValueChangeListener(onChange ->
                buttonValueChange.buttonAction(VaadinService.getCurrent(), UI.getCurrent(), onChange.getValue())
        );

        add(createButton(), tokensComboBox, loadingText, progressBar);
    }

    public static LoopringMainTabSection create(ButtonValueChange buttonValueChange, BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        return new LoopringMainTabSection(buttonValueChange, showTickerButtonFunction);
    }

    @Override
    protected Button createButton() {
        final var button = new Button("View Trading Pairs");
        button.addClickListener(onClick -> showTickerButtonFunction.accept(VaadinService.getCurrent(), UI.getCurrent()));

        return button;
    }
}
