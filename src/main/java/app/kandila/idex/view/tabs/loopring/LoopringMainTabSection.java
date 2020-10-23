package app.kandila.idex.view.tabs.loopring;

import app.kandila.idex.view.tabs.MainTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.server.VaadinService;

import java.util.function.BiConsumer;

public class LoopringMainTabSection extends MainTabSection {

    private LoopringMainTabSection(ButtonValueChange buttonValueChange,
                                   BiConsumer<VaadinService, UI> showTickerButtonFunction) {

        super(buttonValueChange, showTickerButtonFunction, "Loopring Markets");

        add(createButton(), tokensComboBox, loadingText, progressBar);
    }

    public static LoopringMainTabSection create(ButtonValueChange buttonValueChange,
                                                BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        return new LoopringMainTabSection(buttonValueChange, showTickerButtonFunction);
    }
}
