package io.hammerhall.springcontext.core.air;

import java.util.Optional;

/**
 * Книга сигналов: что значит каждое имя в телеграммах. Лежит она в другом городе, поэтому каждый вопрос — это звонок.
 */
public interface SignalBook {

    /** Что значит имя; пусто — такого имени в книге нет. */
    Optional<String> meaning(String name);
}
