package io.hammerhall.springcontext.core.air;

/**
 * Узел связи: через него говорят с бортами. Линий у него несколько, один разговор занимает одну.
 */
public interface RadioHub {

    /**
     * Поговорить с бортом. Пока идёт разговор, метод не возвращается. Все линии заняты — узел отказывает сразу, ошибкой
     * {@link IllegalStateException}: сам он никого в очередь не ставит. Борт не ответил — {@link NoAnswerException}.
     */
    void talk(String flight);
}
