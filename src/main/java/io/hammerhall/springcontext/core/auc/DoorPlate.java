package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Табличка у входа: какие отделы сейчас открыты, сверху вниз.
 *
 * @param departments коды отделов: {@code art}, {@code clocks}
 */
public record DoorPlate(List<String> departments) {

    public DoorPlate {
        departments = List.copyOf(departments);
    }
}
