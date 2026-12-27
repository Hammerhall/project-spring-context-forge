package io.hammerhall.springcontext.core.air;

/**
 * Телефон в холле гостиницы.
 */
public interface HotelPhone {

    /** Линия, по которой с него звонят в центр бронирования. */
    CentreLine line();
}
