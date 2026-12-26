package io.hammerhall.springcontext.core.air;

import java.time.Instant;

/**
 * Настоящие часы.
 */
public final class SystemAirportClock implements AirportClock {

    @Override
    public Instant now() {
        return Instant.now();
    }
}
