package io.hammerhall.springcontext.core.air;

/**
 * Принтер квитанций: один на весь зал и печатает не спеша.
 */
public interface SlipPrinter {

    /** Напечатать квитанцию: {@code Орлова: 14300 ₽}. Пока лист не вышел, метод не возвращается. */
    void print(String slip);
}
