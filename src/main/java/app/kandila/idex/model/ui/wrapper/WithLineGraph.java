package app.kandila.idex.model.ui.wrapper;

import reactor.core.publisher.Mono;

import java.util.List;
import java.util.function.Supplier;

public interface WithLineGraph<T> {
    Supplier<Mono<List<T>>> tradesFlux();
}
