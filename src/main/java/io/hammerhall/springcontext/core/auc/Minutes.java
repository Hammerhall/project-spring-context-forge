package io.hammerhall.springcontext.core.auc;

import java.time.Instant;

/**
 * Протокол дома: кто, что и когда.
 */
public interface Minutes {

    /**
     * Записать строку в протокол.
     *
     * @param who  служба: простое имя её класса, {@code Rostrum}
     * @param what что она сделала: имя метода, {@code strike}
     * @param when когда начала
     */
    void write(String who, String what, Instant when);
}
