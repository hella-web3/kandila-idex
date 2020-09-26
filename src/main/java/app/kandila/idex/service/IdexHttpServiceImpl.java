package app.kandila.idex.service;

import app.kandila.idex.model.rest.Time;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class IdexHttpServiceImpl {
    @Autowired
    WebClient webClient;

    public Mono<String> ping() {
        return webClient.get()
                .uri("/v1/ping")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(String.class));
    }

    public Mono<Time> time() {
        return webClient.get()
                .uri("/v1/time")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(Time.class));
    }
}
