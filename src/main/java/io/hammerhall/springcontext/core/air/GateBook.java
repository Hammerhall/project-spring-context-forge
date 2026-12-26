package io.hammerhall.springcontext.core.air;

/**
 * Книга у выхода: кто подошёл и чем это кончилось.
 */
public interface GateBook {

    /** Записать строку: пассажир и исход. */
    void write(String passenger, String outcome);
}
