package io.hammerhall.springcontext.core.sto;

import java.util.OptionalInt;

/** Книга испытаний: помнит, до какой доли дошёл новичок, и между запусками приложения тоже. */
public interface TrialBook {

    /** Последняя запись; пусто — испытание ещё не начинали. */
    OptionalInt last();

    /** Записать новую долю, в процентах; ноль — новичок отстранён. */
    void write(int share);
}
