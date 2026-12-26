package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/** Счёт покупателю. Лежит в конторе, и до оплаты в нём могут поправить сумму. */
public final class Invoice {

    private final int number;
    private final String buyer;
    private volatile Money sum;

    public Invoice(int number, String buyer, Money sum) {
        this.number = number;
        this.buyer = Objects.requireNonNull(buyer, "buyer");
        this.sum = Objects.requireNonNull(sum, "sum");
    }

    public int number() {
        return number;
    }

    public String buyer() {
        return buyer;
    }

    /** Поправить сумму. */
    public void change(Money sum) {
        this.sum = Objects.requireNonNull(sum, "sum");
    }

    /** Что написано в счёте сейчас: {@code Счёт 7: 18 500 ₽}. */
    public String text() {
        return "Счёт " + number + ": " + sum;
    }
}
