package io.hammerhall.springcontext.core.auc;

/**
 * Протокол приёмной: строка на каждое обращение к службам.
 */
public interface CallNotes {

    /** Записать строку. */
    void write(String line);
}
