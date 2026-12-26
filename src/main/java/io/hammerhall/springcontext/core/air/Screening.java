package io.hammerhall.springcontext.core.air;

/**
 * Досмотр у выхода.
 */
public interface Screening {

    /** Досмотреть пассажира. Нельзя пускать — ошибка, а в её тексте — почему: {@code ножницы в сумке}. */
    void check(String passenger);
}
