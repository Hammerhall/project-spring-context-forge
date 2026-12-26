package io.hammerhall.springcontext.core.sto;

import java.time.LocalDate;

/**
 * Строка описи: что лежало на складе и когда это пересчитали.
 *
 * @param goods   товар
 * @param pieces  сколько штук на полке
 * @param cracked сколько из них с трещиной
 * @param counted когда пересчитали
 */
public record OldInventory(String goods, int pieces, int cracked, LocalDate counted) {
}
