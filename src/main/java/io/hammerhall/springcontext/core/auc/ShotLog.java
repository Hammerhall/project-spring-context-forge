package io.hammerhall.springcontext.core.auc;

/** Тетрадь неудач: по ней утром решают, какой лот переснять, пока его не увезли. */
public interface ShotLog {

    /** Записать, что снимка этого лота нет и почему. */
    void failed(String lotNumber, Throwable why);
}
