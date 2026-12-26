package io.hammerhall.springcontext.core.air;

import java.time.LocalDateTime;

/**
 * Стол брони: место держат за пассажиром, пока он не заплатил.
 */
public final class HoldDesk {

    private final HoldRules rules;

    public HoldDesk(HoldRules rules) {
        this.rules = rules;
    }

    /** Когда снимут бронь, которую оформили в это время. */
    public LocalDateTime expires(LocalDateTime booked) {
        return booked.plus(rules.term());
    }

    /** Когда напомнят о брони, которую оформили в это время. */
    public LocalDateTime reminds(LocalDateTime booked) {
        return expires(booked).minus(rules.notice());
    }
}
