package io.hammerhall.springcontext.core.air;

import java.time.Duration;

/**
 * Правила брони: сколько она держится и когда о ней напомнить.
 */
public interface HoldRules {

    /** Сколько держится бронь. */
    Duration term();

    /** За сколько до конца напомнить пассажиру. */
    Duration notice();
}
