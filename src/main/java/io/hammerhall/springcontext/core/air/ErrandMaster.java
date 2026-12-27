package io.hammerhall.springcontext.core.air;

/**
 * Мастер: делает дела одного вида.
 *
 * @param <E> вид дела
 * @param <R> ответ, который ждут на такое дело
 */
public interface ErrandMaster<E extends Errand<R>, R> {

    /** Сделать дело и ответить. */
    R handle(E errand);
}
