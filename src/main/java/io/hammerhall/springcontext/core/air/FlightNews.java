package io.hammerhall.springcontext.core.air;

/**
 * Новость о рейсе.
 *
 * @param flight номер рейса
 * @param text   что случилось
 */
public record FlightNews(String flight, String text) {
}
