package io.hammerhall.springcontext.core.air;

/**
 * Частота, на которой говорят по радио.
 *
 * @param khz килогерцы: 118,1 МГц — это 118100
 */
public record Frequency(int khz) {

    public Frequency {
        if (khz < 1) {
            throw new IllegalArgumentException("Частот меньше килогерца здесь не бывает: " + khz);
        }
    }
}
