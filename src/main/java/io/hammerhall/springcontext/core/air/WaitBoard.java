package io.hammerhall.springcontext.core.air;

/**
 * Табло ожидания у диспетчера: кого и сколько ждать. Срок вышел, а работа не кончилась — на табло загорается тревога.
 */
public interface WaitBoard {

    /** Работа началась: ждать не дольше стольких минут. */
    void expect(String service, String work, int minutes);

    /** Работа кончилась, удачно или нет: больше не ждать. */
    void done(String service, String work);
}
