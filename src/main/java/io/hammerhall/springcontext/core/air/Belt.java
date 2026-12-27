package io.hammerhall.springcontext.core.air;

/**
 * Лента выдачи в зале прилёта — для вещей одного рода.
 *
 * @param <T> что на ней едет
 */
public interface Belt<T> {

    /** Где она: «зал 1». */
    String place();
}
