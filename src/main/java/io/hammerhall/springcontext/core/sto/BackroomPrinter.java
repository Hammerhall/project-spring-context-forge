package io.hammerhall.springcontext.core.sto;

/** Принтер чеков: стоит в подсобке. */
public interface BackroomPrinter {

    /** Напечатать чек: {@code чек 17}. Имя кассира принтер узнаёт сам. */
    void print(String receipt);
}
