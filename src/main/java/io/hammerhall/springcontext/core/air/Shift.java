package io.hammerhall.springcontext.core.air;

/**
 * Смена в аэропорту.
 */
public interface Shift {

    /** Номер нынешней смены. Каждая новая смена получает новый номер, прежние не повторяются. */
    int number();
}
