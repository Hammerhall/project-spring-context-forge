package io.hammerhall.springcontext.core.air;

/**
 * Очередь желающих: пассажиры, которые ждут, не освободится ли место получше.
 */
public interface SeatQueue {

    /** Место свободно: предложить его тем, кто ждёт. */
    void offer(String seat);
}
