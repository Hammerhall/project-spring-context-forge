package io.hammerhall.springcontext.core.auc;

/**
 * Глашатай: говорит так, чтобы услышал весь зал.
 */
public interface Herald {

    /** Сказать залу одну фразу. */
    void say(String words);
}
