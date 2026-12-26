package io.hammerhall.springcontext.core.auc;

import java.time.Duration;
import java.util.Objects;

/**
 * Перевозчик: где стоит и как быстро подаёт машину.
 *
 * @param address где его найти: «Садовая, 8»
 * @param pickup  за сколько подаёт машину
 */
public record Carrier(String address, Duration pickup) {

    public Carrier {
        Objects.requireNonNull(address, "address");
        Objects.requireNonNull(pickup, "pickup");
    }
}
