package app.kandila.idex;

import com.vaadin.flow.component.UI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.reactive.ReactiveSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.reactive.ReactiveUserDetailsServiceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.rsocket.RSocketSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

import javax.annotation.PreDestroy;

//TODO Enable Security in Prod
@SpringBootApplication(exclude = {ReactiveUserDetailsServiceAutoConfiguration.class, SecurityAutoConfiguration.class, ReactiveSecurityAutoConfiguration.class, RSocketSecurityAutoConfiguration.class})
public class IdexApplication {
    private static final Logger logger = LoggerFactory.getLogger(IdexApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(IdexApplication.class, args);
    }

    @PreDestroy
    public void onExit() {
        UI.getCurrent().getSession().close();
        UI.getCurrent().close();
    }
}
