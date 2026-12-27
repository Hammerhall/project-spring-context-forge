package io.hammerhall.springcontext.core.air;

/**
 * Служба, которая заказывает номера пассажирам задержанного рейса.
 */
@FunctionalInterface
public interface HotelBooker {

    /** Заказать номера; ответ — что сказала гостиница. */
    String book(String flight);
}
