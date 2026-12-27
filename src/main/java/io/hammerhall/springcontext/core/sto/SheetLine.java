package io.hammerhall.springcontext.core.sto;

import java.time.Instant;

/**
 * Строка листка на стене: одна работа, которую магазин делает по расписанию.
 *
 * @param work что за работа
 * @param rule по какому правилу её делают
 * @param next когда сделают в следующий раз
 */
public record SheetLine(String work, String rule, Instant next) {
}
