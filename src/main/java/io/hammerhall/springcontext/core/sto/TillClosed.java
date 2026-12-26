package io.hammerhall.springcontext.core.sto;

/**
 * Новость: кассу закрыли.
 *
 * @param till номер кассы
 */
public record TillClosed(int till) {
}
