package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Расписание аэропорта на сутки. Собирают его долго.
 */
public interface BigSchedule {

    /** Рейсы по порядку: {@code SU-20 10:40}. */
    List<String> flights();
}
