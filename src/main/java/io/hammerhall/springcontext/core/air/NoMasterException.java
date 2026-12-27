package io.hammerhall.springcontext.core.air;

/**
 * За такое дело в аэропорту никто не берётся.
 */
public class NoMasterException extends RuntimeException {

    /** Вид дела: {@code CallTug}. */
    public NoMasterException(String errand) {
        super("Некому заняться делом " + errand);
    }
}
