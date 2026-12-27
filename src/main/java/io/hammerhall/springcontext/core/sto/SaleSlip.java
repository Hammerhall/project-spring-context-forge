package io.hammerhall.springcontext.core.sto;

/**
 * Чек одной покупки.
 *
 * @param discount скидка, с которой её посчитали, в процентах
 * @param total    сколько заплатил покупатель, в рублях
 */
public record SaleSlip(int discount, int total) {
}
