package io.hammerhall.springcontext.core.air;

/**
 * Руление: кто ведёт борт по дорожкам от стоянки до полосы.
 */
public interface Taxiing {

    /** Разрешить рейсу руление; ответ — по какой дорожке он поедет. */
    String taxi(String flight);
}
