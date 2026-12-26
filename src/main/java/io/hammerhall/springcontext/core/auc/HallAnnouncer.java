package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Ведущий зала: перед торгами читает залу заключение эксперта.
 */
public final class HallAnnouncer {

    private final Expertise expertise;

    public HallAnnouncer(Expertise expertise) {
        this.expertise = Objects.requireNonNull(expertise, "expertise");
    }

    /** Что услышит зал: {@code Карманные часы, 1912: лот L-101 осмотрен}. */
    public String announce(Lot lot) {
        return lot.title() + ": " + expertise.verdict(lot);
    }
}
