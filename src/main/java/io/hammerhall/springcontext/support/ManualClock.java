package io.hammerhall.springcontext.support;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

/**
 * Ручные часы проверки: идут, только когда их двигают. Читать можно из любого потока.
 *
 * <pre>{@code
 * ManualClock clock = ManualClock.at("2026-12-22T09:59:59Z");
 * clock.pass(Duration.ofSeconds(1));
 * }</pre>
 */
public final class ManualClock extends Clock {

    private final ZoneId zone;
    private final Now now;

    /** Одно «сейчас» на все часы, которые различаются только поясом. */
    private static final class Now {
        volatile Instant value;
    }

    private ManualClock(Now now, ZoneId zone) {
        this.now = now;
        this.zone = zone;
    }

    /** Часы стоят на этом моменте: {@code 2026-12-22T10:00:00Z}. Пояс — UTC, другой — {@link #withZone}. */
    public static ManualClock at(String instant) { return at(Instant.parse(instant)); }

    public static ManualClock at(Instant instant) {
        Now now = new Now();
        now.value = instant;
        return new ManualClock(now, ZoneOffset.UTC);
    }

    /** Прошло столько времени. */
    public void pass(Duration time) { set(now.value.plus(time)); }

    /** Теперь такой момент; назад часы не идут. */
    public void set(Instant instant) {
        if (instant.isBefore(now.value)) {
            throw new IllegalArgumentException("Часы назад не идут: сейчас " + now.value + ", просят " + instant);
        }
        now.value = instant;
    }

    @Override public Instant instant() { return now.value; }
    @Override public ZoneId getZone() { return zone; }

    /** Те же часы в другом поясе: двигаются вместе. */
    @Override public ManualClock withZone(ZoneId zone) { return new ManualClock(now, zone); }

    @Override public String toString() { return "ручные часы: " + now.value; }
}
