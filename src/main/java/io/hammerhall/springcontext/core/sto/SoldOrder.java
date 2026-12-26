package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Проданный заказ, как его прислала касса, приложение или сайт.
 *
 * @param number номер заказа: {@code З-10482}
 * @param dept   из какого отдела товар — словами того, кто прислал
 * @param pay    чем платили — словами терминала: {@code карта *4417}
 */
public record SoldOrder(String number, String dept, String pay) {

    public SoldOrder {
        Objects.requireNonNull(number, "number");
        Objects.requireNonNull(dept, "dept");
        Objects.requireNonNull(pay, "pay");
    }
}
