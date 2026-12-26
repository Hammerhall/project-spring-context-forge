package io.hammerhall.springcontext.core.air;

/**
 * Что просит служба.
 *
 * @param type     класс или интерфейс; подходит служба этого класса и любого, который можно на его место поставить
 * @param everyone {@code false} — нужна ровно одна служба; {@code true} — все, кто подходит, списком
 */
public record Need(Class<?> type, boolean everyone) {

    /** Одна служба этого типа. */
    public static Need one(Class<?> type) {
        return new Need(type, false);
    }

    /** Все службы этого типа. */
    public static Need all(Class<?> type) {
        return new Need(type, true);
    }
}
