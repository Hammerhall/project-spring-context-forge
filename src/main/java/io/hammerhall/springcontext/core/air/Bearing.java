package io.hammerhall.springcontext.core.air;

/**
 * Пеленгатор: показывает, в какой стороне маяк.
 *
 * @param beacon маяк, на который он настроен
 */
public record Bearing(Beacon beacon) {

    /** Строка на приборе: {@code пеленг на «Север»}. */
    public String line() {
        return "пеленг на «" + beacon.name() + "»";
    }
}
