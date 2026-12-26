package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * График работы на неделю.
 *
 * @param weekdays часы в будни: {@code 9:00–21:00}
 * @param weekend  часы в выходные
 */
public record WeekPlan(String weekdays, String weekend) {

    public WeekPlan {
        Objects.requireNonNull(weekdays, "weekdays");
        Objects.requireNonNull(weekend, "weekend");
    }
}
