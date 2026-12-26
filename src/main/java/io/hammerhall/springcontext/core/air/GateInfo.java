package io.hammerhall.springcontext.core.air;

/**
 * Справка зала вылета: к какому выходу идти. Ответ приходит не сразу: зал сначала уточняет.
 */
@FunctionalInterface
public interface GateInfo {

    /** Выход, с которого улетает рейс: {@code 12}. Рейс зал не нашёл — {@link IllegalArgumentException}. */
    String gate(String flight);
}
