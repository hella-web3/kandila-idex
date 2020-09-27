package app.kandila.idex.listener;

import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApplicationServiceInitListener
        implements VaadinServiceInitListener {
    private static final Logger logger = LoggerFactory.getLogger(ApplicationServiceInitListener.class);

    @Override
    public void serviceInit(ServiceInitEvent event) {
        event.addBootstrapListener(response -> {
            // BoostrapListener to change the bootstrap page


        });
    }
}