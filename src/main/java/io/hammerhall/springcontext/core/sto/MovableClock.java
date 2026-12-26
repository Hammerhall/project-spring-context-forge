package io.hammerhall.springcontext.core.sto;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Objects;

/**
 * Часы, которые сами не идут: показывают то время, на какое их поставили.
 */
public final class MovableClock extends Clock {

    private volatile Instant now;

    /** Поставить на это время. */
    public MovableClock(Instant now) {
        this.now = Objects.requireNonNull(now, "now");
    }

    /** Переставить — вперёд или назад. */
    public void moveTo(Instant moment) {
        now = Objects.requireNonNull(moment, "moment");
    }

    @Override
    public Instant instant() {
        return now;
    }

    @Override
    public ZoneId getZone() {
        return ZoneOffset.UTC;
    }

    /** Те же часы: по другому поясу их не переводят. */
    @Override
    public Clock withZone(ZoneId zone) {
        throw new UnsupportedOperationException("Эти часы — только по Гринвичу");
    }
}
