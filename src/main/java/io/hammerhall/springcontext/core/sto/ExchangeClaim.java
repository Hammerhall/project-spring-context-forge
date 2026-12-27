package io.hammerhall.springcontext.core.sto;

/**
 * Обмен: покупатель хочет такой же товар, но другой.
 *
 * @param receipt номер чека
 * @param wanted  на что меняют: {@code чашка с синей каймой}
 */
public record ExchangeClaim(int receipt, String wanted) implements Claim {
}
