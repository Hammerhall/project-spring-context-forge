package io.hammerhall.springcontext.core.auc;

/**
 * Денежный ящик кассы: деньги кладут, пока он открыт; закрыли — сумма больше не меняется.
 */
public class CashDrawer implements AutoCloseable {

    private Money total = Money.rubles(0);
    private boolean closed;

    /** Положить деньги в ящик. */
    public synchronized void put(Money money) {
        if (closed) {
            throw new IllegalStateException("Ящик уже закрыт: смена кончилась");
        }
        total = total.plus(money);
    }

    /** Сколько в ящике. */
    public synchronized Money total() {
        return total;
    }

    public synchronized boolean isClosed() {
        return closed;
    }

    /** Закрыть ящик и сдать его бухгалтеру. */
    @Override
    public synchronized void close() {
        closed = true;
    }
}
