package io.hammerhall.springcontext.core.air;

/**
 * Партнёр ответил отказом.
 */
public class PartnerRefusedException extends RuntimeException {

    public PartnerRefusedException(String partner) {
        super(partner + ": отказ");
    }
}
