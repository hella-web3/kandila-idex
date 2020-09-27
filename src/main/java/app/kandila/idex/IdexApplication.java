package app.kandila.idex;

import app.kandila.idex.service.IdexHttpServiceImpl;
import app.kandila.idex.service.IdexRsocketWssService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.reactive.ReactiveSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.reactive.ReactiveUserDetailsServiceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.rsocket.RSocketSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

//TODO Enable Security in Prod


@SpringBootApplication(exclude = {ReactiveUserDetailsServiceAutoConfiguration.class, SecurityAutoConfiguration.class, ReactiveSecurityAutoConfiguration.class, RSocketSecurityAutoConfiguration.class})
public class IdexApplication implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(IdexApplication.class);

    @Autowired
    IdexRsocketWssService idexRsocketWssService;

    @Autowired
    IdexHttpServiceImpl idexHttpService;

    public static void main(String[] args) {
        SpringApplication.run(IdexApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("Running Idex HTTP Svc");
    }
}
