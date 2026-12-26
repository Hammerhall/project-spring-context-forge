package io.hammerhall.springcontext.core.air;

/**
 * Партнёр не ответил на обращение.
 */
public class PartnerSilentException extends RuntimeException {

    public PartnerSilentException(String partner) {
        super(partner + ": нет ответа");
    }
}
