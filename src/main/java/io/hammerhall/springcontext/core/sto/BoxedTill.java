package io.hammerhall.springcontext.core.sto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Касса «из коробки»: включил — и торгуй.
 *
 * @param tapeWidth ширина чековой ленты, в миллиметрах
 * @param zone      по часам какого пояса печатать время
 * @param rounding  как округлять сумму
 */
public record BoxedTill(int tapeWidth, ZoneId zone, Rounding rounding) {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

    public BoxedTill {
        if (tapeWidth <= 0) {
            throw new IllegalArgumentException("Такой ленты не бывает: " + tapeWidth + " мм");
        }
        Objects.requireNonNull(zone, "zone");
        Objects.requireNonNull(rounding, "rounding");
    }

    /** Чек: {@code 17:05 1250,90 ₽}. */
    public String receipt(Money sum, Instant when) {
        String kopecks = rounding == Rounding.RUBLE ? "" : ",%02d".formatted(sum.kopecks());
        return TIME.format(when.atZone(zone)) + " " + sum.rubles() + kopecks + " ₽";
    }
}
