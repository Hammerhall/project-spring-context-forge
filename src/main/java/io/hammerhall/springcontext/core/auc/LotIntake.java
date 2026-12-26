package io.hammerhall.springcontext.core.auc;

import java.util.List;
import java.util.Objects;

/**
 * Приём лотов на комиссию: каждый лот осматривает стол экспертизы, а протокол осмотра уходит владельцу вещи.
 */
public final class LotIntake {

    private final ExpertiseDesk desk;

    public LotIntake(ExpertiseDesk desk) {
        this.desk = Objects.requireNonNull(desk, "desk");
    }

    /** Принять лот — после осмотра. */
    public String accept(Lot lot) {
        return desk.verdict(lot);
    }

    /** Протокол осмотра для владельца вещи. */
    public List<String> protocol() {
        return desk.protocol();
    }
}
