package io.hammerhall.springcontext.core.sto;

/**
 * Весы, которые раздаёт магазинам сеть.
 *
 * @param maxKg самый тяжёлый груз, в килограммах
 */
public record NetScales(int maxKg) implements Scales {
}
