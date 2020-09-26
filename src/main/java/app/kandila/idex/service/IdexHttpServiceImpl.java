package app.kandila.idex.service;

import app.kandila.idex.model.idex.rest.Asset;
import app.kandila.idex.model.idex.rest.Time;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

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

    public Mono<List<Asset>> assets() {
        return webClient.get()
                .uri("/v1/assets")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(new ParameterizedTypeReference<List<Asset>>() {
                }));
    }

    public Mono<String> tickers() {
        return webClient.get()
                .uri("/v1/tickers")
                .exchange()
                .flatMap(clientResponse -> clientResponse.bodyToMono(String.class));
    }
}
