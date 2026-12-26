package io.hammerhall.springcontext.core.air;

/**
 * Метеосводка: что говорят о погоде над аэропортом.
 */
public interface Forecast {

    /** Погода на сегодня: «туман до полудня». */
    String today();
}
