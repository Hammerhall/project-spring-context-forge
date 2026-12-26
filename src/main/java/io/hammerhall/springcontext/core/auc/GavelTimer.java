package io.hammerhall.springcontext.core.auc;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

/**
 * Таймер молотка: после поздней ставки торги продлевают, чтобы зал успел ответить.
 */
public final class GavelTimer {

    private final Duration extension;

    /** Таймер со сроком продления — он больше нуля. */
    public GavelTimer(Duration extension) {
        this.extension = Objects.requireNonNull(extension, "extension");
        if (!extension.isPositive()) {
            throw new IllegalArgumentException("Срок продления не бывает нулевым: " + extension);
        }
    }

    /** На сколько продлевают торги. */
    public Duration extension() {
        return extension;
    }

    /**
     * Когда ударит молоток: не раньше назначенного часа и не раньше, чем пройдёт срок продления после последней ставки.
     *
     * @param planned на какой час назначен конец торгов
     * @param lastBid когда пришла последняя ставка — в тот же день
     */
    public LocalTime closing(LocalTime planned, LocalTime lastBid) {
        LocalTime extended = lastBid.plus(extension);
        return extended.isAfter(planned) ? extended : planned;
    }
}
