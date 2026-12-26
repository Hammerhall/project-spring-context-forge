package io.hammerhall.springcontext.core.auc;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/** Голос часов: что они говорят в эту минуту. */
public final class ChimeText {

    private static final DateTimeFormatter HOUR = DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneOffset.UTC);

    /** Что сказать сейчас: {@code Бом! 19:00}. */
    public String at(Instant now) {
        return "Бом! " + HOUR.format(now);
    }
}
