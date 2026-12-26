package io.hammerhall.springcontext.core.auc;

/**
 * Как дом зовёт гостей на торги.
 */
public interface InviteWay {

    /** Позвать гостя; ответ — что для этого сделали. */
    String invite(String guest);
}
