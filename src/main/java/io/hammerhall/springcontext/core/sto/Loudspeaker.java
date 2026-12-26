package io.hammerhall.springcontext.core.sto;

/** Громкая связь: что сказали, слышит весь зал. */
public interface Loudspeaker {

    /** Сказать на весь зал. */
    void say(String words);
}
