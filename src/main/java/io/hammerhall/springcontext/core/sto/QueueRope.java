package io.hammerhall.springcontext.core.sto;

/**
 * Лента перед кассой: кто встал в очередь, тот за лентой и стоит.
 */
public final class QueueRope {

    private int length;

    /** Человек встал в очередь. */
    public synchronized void join() {
        length++;
    }

    /** Человек из очереди ушёл: расплатился или передумал. */
    public synchronized void leave() {
        if (length == 0) {
            throw new IllegalStateException("В очереди никого нет");
        }
        length--;
    }

    /** Сколько людей в очереди. */
    public synchronized int length() {
        return length;
    }
}
