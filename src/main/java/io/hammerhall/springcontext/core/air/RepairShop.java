package io.hammerhall.springcontext.core.air;

import java.time.Duration;

/**
 * Договор с одной мастерской.
 *
 * @param term   за сколько она обязана вернуть борт
 * @param places сколько бортов берёт сразу; {@code 0} — сейчас не берёт
 */
public record RepairShop(Duration term, int places) {
}
