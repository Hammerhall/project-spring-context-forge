package io.hammerhall.springcontext.core.air;

import java.util.Set;

/**
 * Карта приложения: какие в нём службы и что их связывает. Карту составляет само приложение, поэтому ответ приходит не
 * сразу.
 */
public interface AirportMap {

    /** Имена всех служб. */
    Set<String> services();

    /** Входы: службы, с которых в приложении начинается любая работа, — касса, табло, утреннее расписание. */
    Set<String> entrances();

    /** Кого просит эта служба, по именам. Службы нет в приложении — {@link IllegalArgumentException}. */
    Set<String> asks(String service);

    /** О каких событиях эта служба объявляет. Службы нет в приложении — {@link IllegalArgumentException}. */
    Set<String> announces(String service);

    /** Какие события эта служба слушает. Службы нет в приложении — {@link IllegalArgumentException}. */
    Set<String> hears(String service);
}
