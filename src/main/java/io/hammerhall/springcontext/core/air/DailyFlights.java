package io.hammerhall.springcontext.core.air;

/**
 * Суточный отчёт авиакомпании: какие рейсы ушли, какие задержались.
 */
public interface DailyFlights {

    /** Подготовить отчёт за прошедшие сутки. */
    void report();
}
