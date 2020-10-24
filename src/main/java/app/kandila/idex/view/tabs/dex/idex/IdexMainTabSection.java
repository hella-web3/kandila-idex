package app.kandila.idex.view.tabs.dex.idex;

import app.kandila.idex.view.tabs.dex.MainTabSection;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinService;

import java.util.function.BiConsumer;

public class IdexMainTabSection extends MainTabSection {
    private IdexMainTabSection(ButtonValueChange buttonValueChange,
                               BiConsumer<VaadinService, UI> showTickerButtonFunction) {

        super(buttonValueChange, showTickerButtonFunction, "IDEX Markets");

        add(createButton(), tokensComboBox, loadingText, progressBar);
    }

    public static IdexMainTabSection create(ButtonValueChange buttonValueChange,
                                            BiConsumer<VaadinService, UI> showTickerButtonFunction) {
        return new IdexMainTabSection(buttonValueChange, showTickerButtonFunction);
    }
}
