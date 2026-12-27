package io.hammerhall.springcontext.core.air;

/**
 * Кто-то назвал настройку: что сказал и где это записано.
 *
 * @param value что сказал
 * @param place где записано
 */
public record Voice(String value, String place) {
}
