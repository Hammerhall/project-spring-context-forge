package io.hammerhall.springcontext.core.air;

/**
 * Склад деталей для тренажёров.
 */
public interface PartsStore {

    /** Взять со склада деталь: просят {@code штурвал}, дают {@code штурвал № 41}. Назад детали не принимают. */
    String take(String part);
}
