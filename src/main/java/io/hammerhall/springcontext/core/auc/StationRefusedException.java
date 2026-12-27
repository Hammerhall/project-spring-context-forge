package io.hammerhall.springcontext.core.auc;

/** Станция ответила отказом: договора с домом больше нет. */
public class StationRefusedException extends RuntimeException {

    /** Отказ с причиной. */
    public StationRefusedException(String message) {
        super(message);
    }
}
