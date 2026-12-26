package io.hammerhall.springcontext.core.auc;

/** Дежурный: к нему идут с вопросами, пока идёт вечер. */
public interface Officer {

    /** Как к нему обращаться: {@code швейцар}. */
    String title();

    /** Ответить гостю. */
    String answer(String question);
}
