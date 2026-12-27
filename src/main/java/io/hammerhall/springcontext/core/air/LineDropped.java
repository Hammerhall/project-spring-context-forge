package io.hammerhall.springcontext.core.air;

/** Связь с центром бронирования оборвалась посреди разговора. */
public class LineDropped extends RuntimeException {

    public LineDropped(String message) {
        super(message);
    }
}
