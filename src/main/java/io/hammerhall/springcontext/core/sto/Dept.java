package io.hammerhall.springcontext.core.sto;

/**
 * Отдел, который разбирает заявки одного вида.
 *
 * @param <C> вид заявок
 */
@FunctionalInterface
public interface Dept<C extends Claim> {

    /** Разобрать заявку; ответ — что сказать покупателю. */
    String settle(C claim);
}
