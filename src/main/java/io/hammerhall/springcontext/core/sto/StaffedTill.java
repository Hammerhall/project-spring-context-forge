package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Касса из штатного расписания.
 */
public final class StaffedTill {

    private final String place;

    /** @param place где стоит: {@code вход} */
    public StaffedTill(String place) {
        this.place = Objects.requireNonNull(place, "place");
    }

    /** Где стоит. */
    public String place() {
        return place;
    }

    /** Позвать покупателя: {@code Свободная касса: вход}. */
    public String call() {
        return "Свободная касса: " + place;
    }
}
