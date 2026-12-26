package io.hammerhall.springcontext.core.air;

/**
 * Салон самолёта: стюард находит пассажиру место.
 */
public interface Cabin {

    /** Усадить пассажира; ответ — место: {@code 14A}. Дверь уже закрыта — {@link IllegalStateException}. */
    String seat(String passenger);
}
