package io.hammerhall.springcontext.core.sto;

import java.time.LocalDate;

/** Производственный календарь. */
public interface WorkCalendar {

    /** Рабочий ли это день. */
    boolean working(LocalDate day);
}
