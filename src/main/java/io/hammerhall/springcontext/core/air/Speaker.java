package io.hammerhall.springcontext.core.air;

/**
 * Динамик в зале ожидания: что ему сказали, то пассажиры и слышат.
 */
@FunctionalInterface
public interface Speaker {

    /** Произнести фразу на весь зал. */
    void say(String phrase);
}
