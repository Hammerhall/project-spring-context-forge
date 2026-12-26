package io.hammerhall.springcontext.core.auc;

/**
 * Книга у дверей хранилища: кто приходил и к какой ячейке.
 */
public interface VisitBook {

    void write(String who, String box);
}
