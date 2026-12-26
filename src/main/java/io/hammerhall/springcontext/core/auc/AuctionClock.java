package io.hammerhall.springcontext.core.auc;

import java.time.Instant;

/**
 * Часы торгов.
 */
public interface AuctionClock {

    Instant now();
}
