package app.kandila.idex.view.tabs.dex;

import com.vaadin.flow.component.combobox.ComboBox;

public class MainTabComboBox extends ComboBox {

    private MainTabComboBox(String label) {
        super(label);
        getElement().setAttribute("theme", "small");
    }

    public static MainTabComboBox create(String label) {
        return new MainTabComboBox(label);
    }
}
