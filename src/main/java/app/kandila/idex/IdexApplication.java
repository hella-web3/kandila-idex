package app.kandila.idex;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IdexApplication implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(IdexApplication.class);


    @Autowired
    IdexService idexService;

    public static void main(String[] args) {
        SpringApplication.run(IdexApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("Running WS Ticker");
        idexService.subscribeTicker().log().subscribe();


    }
}
