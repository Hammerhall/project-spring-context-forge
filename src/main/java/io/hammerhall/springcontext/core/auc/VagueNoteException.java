package io.hammerhall.springcontext.core.auc;

/**
 * Справка ответила отказом: описание слишком общее, по такому не ищут.
 */
public class VagueNoteException extends RuntimeException {

    /** Отказ словами справки. */
    public VagueNoteException(String message) {
        super(message);
    }
}
