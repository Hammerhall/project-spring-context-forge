package io.hammerhall.springcontext.core.sto;

/**
 * Возврат: покупатель хочет назад деньги.
 *
 * @param receipt номер чека
 * @param rubles  сколько он заплатил
 */
public record RefundClaim(int receipt, int rubles) implements Claim {
}
