package io.hammerhall.springcontext.core.auc;

/**
 * Линия сигнализации: по ней датчики на окнах и дверях сообщают, что они живы.
 */
public interface AlarmLine {

    /** Сколько датчиков отвечает прямо сейчас. Ноль — линия молчит. */
    int sensors();
}
