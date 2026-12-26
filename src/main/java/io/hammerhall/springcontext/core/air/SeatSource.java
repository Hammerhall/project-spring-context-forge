package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Источник мест: тот, у кого авиакомпания может взять свободное место на рейс.
 */
public interface SeatSource {

    /** Свободные места на рейс: {@code 7A}; нет ни одного — пустой список. */
    List<String> free(String flight);
}
