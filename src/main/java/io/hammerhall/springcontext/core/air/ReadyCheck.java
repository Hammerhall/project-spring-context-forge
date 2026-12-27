package io.hammerhall.springcontext.core.air;

/**
 * Проверка готовности борта: топливо, люки, экипаж.
 */
public interface ReadyCheck {

    /** Готов ли борт этого рейса. */
    boolean passed(String flight);

    /** Что проверяют: {@code люки}. */
    String what();
}
