package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Вечерние торги: ведёт их один аукционист.
 */
public final class EveningSale {

    private final Auctioneer auctioneer;

    public EveningSale(Auctioneer auctioneer) {
        this.auctioneer = Objects.requireNonNull(auctioneer, "auctioneer");
    }

    /** Начать торги: {@code Торги ведёт Ольга Ветрова}. */
    public String begin() {
        return "Торги ведёт " + auctioneer.name();
    }
}
