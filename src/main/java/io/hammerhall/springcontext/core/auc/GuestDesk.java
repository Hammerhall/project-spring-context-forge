package io.hammerhall.springcontext.core.auc;

/** Стойка в фойе: встречает гостя и выдаёт то, чем он будет торговаться. */
public interface GuestDesk {

    /** Встретить гостя и записать, что ему выдали: {@code Анна Ильина — трубка}. */
    String welcome(String guest);
}
