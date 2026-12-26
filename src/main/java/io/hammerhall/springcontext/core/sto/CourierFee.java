package io.hammerhall.springcontext.core.sto;

/**
 * Сколько стоит курьер.
 *
 * @param price    цена доставки, в рублях
 * @param freeFrom сумма покупки, с которой доставка бесплатна
 */
public record CourierFee(int price, int freeFrom) {
}
