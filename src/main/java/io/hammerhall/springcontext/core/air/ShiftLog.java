package io.hammerhall.springcontext.core.air;

/**
 * Журнал неудач смены: его дежурный читает каждый час.
 */
public interface ShiftLog {

    /**
     * Записать неудачу: {@code failed("SU-20", "почта не отвечает")}.
     *
     * @param flight номер рейса, о котором шла речь
     * @param what   что случилось
     */
    void failed(String flight, String what);
}
