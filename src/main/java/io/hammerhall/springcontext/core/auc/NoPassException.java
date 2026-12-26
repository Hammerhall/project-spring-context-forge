package io.hammerhall.springcontext.core.auc;

/**
 * В хранилище не пустили: пропуска нет.
 */
public class NoPassException extends RuntimeException {

    public NoPassException(String who) {
        super("Нет пропуска: " + who);
    }
}
