package io.hammerhall.springcontext.core.air;

import java.time.Instant;

/**
 * Часы авиакомпании — одно время на всех; местное время аэропорта — по его поясу.
 */
public interface AirportClock {

    Instant now();
}
