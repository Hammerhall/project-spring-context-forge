package io.hammerhall.springcontext.core.sto;

import java.util.List;

/**
 * Тетрадь поставщика: что он привезёт на этой неделе.
 *
 * @param supplier кто привезёт
 * @param lines    строки товара по порядку
 */
public record SupplierNotebook(String supplier, List<GoodsLine> lines) {

    public SupplierNotebook {
        lines = List.copyOf(lines);
    }
}
