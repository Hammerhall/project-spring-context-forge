package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Вахтенный журнал: записи по порядку. Закрытый журнал записей не принимает.
 */
public class Logbook implements AutoCloseable {

    private final String title;
    private final List<String> lines = new ArrayList<>();
    private boolean closed;

    /** Новый журнал с этой надписью на обложке. */
    public Logbook(String title) {
        this.title = Objects.requireNonNull(title, "title");
    }

    /** Что написано на обложке. */
    public String title() {
        return title;
    }

    /** Записать строку. */
    public synchronized void write(String line) {
        if (closed) {
            throw new IllegalStateException("Журнал «" + title + "» закрыт");
        }
        lines.add(line);
    }

    /** Все записи, по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }

    /** Закрыт ли журнал. */
    public synchronized boolean isClosed() {
        return closed;
    }

    /** Закрыть: день закончен, больше в журнал не пишут. */
    @Override
    public synchronized void close() {
        closed = true;
    }
}
