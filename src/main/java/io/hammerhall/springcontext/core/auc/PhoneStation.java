package io.hammerhall.springcontext.core.auc;

/** Телефонная станция города: с ней соединяются один раз, а потом через неё звонят. */
public interface PhoneStation {

    /**
     * Соединиться со станцией. Гудков бывает и минута.
     *
     * @throws StationSilentException  никто не ответил
     * @throws StationRefusedException станция ответила, что соединять дом не будет
     */
    void connect();

    /** Набрать номер. */
    void dial(String number);
}
