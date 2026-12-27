package io.hammerhall.springcontext.core.air;

/**
 * Дело, с которым приходят к диспетчеру: сменить выход, задержать рейс. Само дело — запись: что нужно сделать.
 *
 * @param <R> какой ответ ждёт тот, кто пришёл
 */
public interface Errand<R> {
}
