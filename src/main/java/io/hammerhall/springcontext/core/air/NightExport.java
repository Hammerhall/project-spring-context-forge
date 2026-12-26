package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Ночная выгрузка: отправляет рейсы прошедшего дня в архив.
 */
public final class NightExport {

    private int sent;

    /** Отправить эти рейсы. Список пуст — отправлять нечего. */
    public synchronized void send(List<String> flights) {
        sent += flights.size();
    }

    /** Сколько рейсов отправлено с начала работы. */
    public synchronized int sent() {
        return sent;
    }
}
