package io.hammerhall.springcontext.core.air;

/**
 * Рация: всё, что в неё сказали, слышат самолёты вокруг.
 */
public interface Airwaves {

    /** Сказать фразу в эфир. */
    void say(String phrase);
}
