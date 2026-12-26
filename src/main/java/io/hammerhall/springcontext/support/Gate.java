package io.hammerhall.springcontext.support;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Ворота: работа приложения доходит до них и стоит, пока проверка не откроет. Так видно, кто работает одновременно и кто
 * кого ждёт, — без сна и без гонок. Ворота ставит объект проверки внутри своего метода:
 *
 * <pre>{@code
 * Gate gate = new Gate();
 * SlipPrinter printer = slip -> { gate.pass(); printed.add(slip); };   // объект окружения
 * …
 * desk.sell(flight);          // вернулся, а печать стоит у ворот — значит, кассу она не держит
 * gate.awaitWaiting(1);
 * gate.open();
 * }</pre>
 *
 * <p>Стоять у ворот можно не дольше пяти секунд: неверное решение не вешает проверку, а получает ошибку.
 */
public final class Gate implements AutoCloseable {

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition changed = lock.newCondition();
    private boolean open;
    private int tickets;
    private int waiting;
    private int arrived;

    /** Дойти до ворот и ждать, пока откроют. Зовёт работа приложения. */
    public void pass() {
        lock.lock();
        try {
            arrived++;
            waiting++;
            changed.signalAll();
            try {
                long left = Pending.LIMIT.toNanos();
                while (!open && tickets == 0) {
                    if (left <= 0) {
                        throw new IllegalStateException("Работа простояла у ворот " + Pending.LIMIT.toSeconds()
                                + " с: проверка их не открыла — кто-то ждёт эту работу");
                    }
                    left = changed.awaitNanos(left);
                }
                if (!open) {
                    tickets--;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Работу у ворот прервали", e);
            } finally {
                waiting--;
                changed.signalAll();
            }
        } finally {
            lock.unlock();
        }
    }

    /** Сколько работ стоит у ворот сейчас. */
    public int waiting() { return locked(() -> waiting); }

    /** Сколько работ дошло до ворот за всё время. */
    public int arrived() { return locked(() -> arrived); }

    /** Дождаться, пока у ворот встанут столько работ; не дождались за пять секунд — {@link AssertionError}. */
    public void awaitWaiting(int count) {
        lock.lock();
        try {
            long left = Pending.LIMIT.toNanos();
            while (waiting < count) {
                if (left <= 0) {
                    throw new AssertionError("До ворот дошло работ: " + waiting + ", а ждали " + count);
                }
                left = changed.awaitNanos(left);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AssertionError("Проверку прервали");
        } finally {
            lock.unlock();
        }
    }

    /** Пропустить столько работ — тех, что стоят, или следующих. */
    public void let(int count) {
        locked(() -> tickets += count);
    }

    /** Открыть насовсем. */
    public void open() {
        locked(() -> { open = true; return 0; });
    }

    /** То же, что {@link #open()}: за проверкой никто не остаётся стоять. */
    @Override public void close() { open(); }

    private int locked(java.util.function.IntSupplier action) {
        lock.lock();
        try {
            int result = action.getAsInt();
            changed.signalAll();
            return result;
        } finally {
            lock.unlock();
        }
    }
}
