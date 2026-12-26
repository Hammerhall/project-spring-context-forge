package io.hammerhall.springcontext.core.auc;

/**
 * Телефон перевозчика. Линия старая и рвётся посреди разговора.
 */
public interface CarrierPhone {

    /**
     * Позвонить и заказать машину за лотом.
     *
     * @param lotNumber номер лота: {@code L-101}
     * @return ответ перевозчика: {@code машина 12 едет за L-101}
     * @throws LineBrokenException линия оборвалась, машина не заказана
     */
    String order(String lotNumber);
}
