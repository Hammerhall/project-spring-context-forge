package io.hammerhall.springcontext.core.auc;

import org.springframework.boot.ExitCodeGenerator;

/**
 * Ночной отчёт склада. Вещи не досчитались — склад жалуется: его код завершения 4.
 */
public class StoreReport implements ExitCodeGenerator {

    private boolean complains;

    /** На складе не досчитались вещи. */
    public void thingIsMissing() {
        complains = true;
    }

    /** На что жалуется склад: 4 — не досчитались, 0 — всё хорошо. */
    @Override
    public int getExitCode() {
        return complains ? 4 : 0;
    }
}
