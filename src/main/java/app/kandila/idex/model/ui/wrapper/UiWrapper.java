package app.kandila.idex.model.ui.wrapper;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinService;

import java.util.function.Supplier;

public interface UiWrapper {

    Supplier<UI> currentUi();
    Supplier<VaadinService> vaadinService();
}
