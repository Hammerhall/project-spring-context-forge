package io.hammerhall.springcontext.core.auc;

/**
 * Серебряный колокольчик дома: ударом в него открывают лот. Удары считает с того дня, как его повесили.
 */
public final class SilverBell {

    private int strokes;

    /** Ударить. Возвращает, какой это удар по счёту: {@code 1}, {@code 2} и дальше. */
    public synchronized int strike() {
        return ++strokes;
    }

    /** Сколько было ударов. */
    public synchronized int strokes() {
        return strokes;
    }
}
