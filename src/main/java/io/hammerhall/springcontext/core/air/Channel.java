package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Радиоканал: по нему вызывают борт.
 */
public interface Channel {

    /** На каких частотах слушает этот борт — по порядку: основная, запасная, аварийная. Их всегда три. */
    List<String> frequencies(String board);

    /**
     * Вызвать борт на этой частоте; ответ — слова экипажа. Никто не ответил — {@link NoAnswerException}. Любая другая
     * ошибка — поломка самого передатчика.
     */
    String call(String board, String frequency);
}
