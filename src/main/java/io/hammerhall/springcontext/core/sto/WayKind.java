package io.hammerhall.springcontext.core.sto;

/**
 * Вид доставки, о котором магазин знает.
 *
 * @param name слово, которым он назван в настройках: {@code courier}
 * @param type запись, в которой лежат его поля
 */
public record WayKind(String name, Class<? extends WayToBuyer> type) {
}
