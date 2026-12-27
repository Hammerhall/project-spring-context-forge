package io.hammerhall.springcontext.core.air;

/**
 * Линия связи с центром бронирования: по ней стойка узнаёт место пассажира.
 */
public interface CentreLine {

    /** Спросить место: один звонок. Связь оборвалась — {@link LineDropped}. */
    String seat(String passenger);
}
