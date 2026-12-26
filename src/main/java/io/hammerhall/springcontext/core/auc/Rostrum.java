package io.hammerhall.springcontext.core.auc;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Кафедра аукциониста: с неё открывают лоты — ударом колокольчика и строкой в ведомости.
 */
public final class Rostrum {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneOffset.UTC);

    private final SilverBell bell;
    private final SaleLedger ledger;
    private final AuctionClock clock;

    public Rostrum(SilverBell bell, SaleLedger ledger, AuctionClock clock) {
        this.bell = Objects.requireNonNull(bell, "bell");
        this.ledger = Objects.requireNonNull(ledger, "ledger");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Открыть лот: удар колокольчика и строка {@code 10:15 · L-101 · удар 1}. */
    public void open(String lotNumber) {
        ledger.write(TIME.format(clock.now()) + " · " + lotNumber + " · удар " + bell.strike());
    }
}
