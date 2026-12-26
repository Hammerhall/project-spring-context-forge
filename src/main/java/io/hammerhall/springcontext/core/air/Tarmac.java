package io.hammerhall.springcontext.core.air;

/**
 * Приборы на стоянке: что показывают датчики самолёта.
 */
public interface Tarmac {

    /** Сколько тонн топлива в баках. */
    int fuel(Flight flight);

    /** Сколько тонн груза в трюме. */
    int cargo(Flight flight);
}
