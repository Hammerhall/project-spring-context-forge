package io.hammerhall.springcontext.core.air;

/**
 * Книга дел терминала: чем кончилось каждое принятое дело. По ней после ремонта решают, кому звонить и что переделывать.
 */
public interface ClosingBook {

    /** Дело сделано. */
    void done(String work);

    /** Дело сорвалось само: ошибка — та, с которой оно кончилось. */
    void failed(String work, Throwable error);

    /** Дело отменили: терминал закрылся раньше, чем его успели сделать. */
    void cancelled(String work);
}
