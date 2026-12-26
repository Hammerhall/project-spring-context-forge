package io.hammerhall.springcontext.core.auc;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Афиша на двери дома: дата по часам торгов и первая строка набора.
 */
public final class WallPoster {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final TypeSet set;
    private final AuctionClock clock;

    public WallPoster(TypeSet set, AuctionClock clock) {
        this.set = Objects.requireNonNull(set, "set");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Новый оттиск: {@code 22.12.2026 · Торги в большом зале, начало в 19:00}. Дата — по UTC. */
    public String print() {
        return DATE.format(LocalDate.ofInstant(clock.now(), ZoneOffset.UTC)) + " · " + set.lines().getFirst();
    }
}
