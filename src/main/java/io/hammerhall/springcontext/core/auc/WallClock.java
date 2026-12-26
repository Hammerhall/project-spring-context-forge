package io.hammerhall.springcontext.core.auc;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Настенные часы: идут по часам компьютера и показывают время до минуты.
 */
public final class WallClock implements AuctionClock {

    @Override
    public Instant now() {
        return Instant.now().truncatedTo(ChronoUnit.MINUTES);
    }
}
