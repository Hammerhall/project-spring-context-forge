package io.hammerhall.springcontext.core.auc;

import java.util.Map;
import java.util.TreeMap;

/**
 * Стол задатков: знает, сколько берут с участника в каждом зале и до какой суммы он может торговаться.
 */
public class DepositDesk {

    private final Map<String, String> signs = new TreeMap<>();

    /**
     * Открыть зал.
     *
     * @param hall    как зал называется
     * @param deposit задаток, в рублях
     * @param limit   лимит ставки, в рублях
     */
    public void open(String hall, int deposit, int limit) {
        signs.put(hall, "задаток " + deposit + ", ставки до " + limit);
    }

    /** Табличка на входе в зал: {@code задаток 5000, ставки до 100000}. */
    public String sign(String hall) {
        String sign = signs.get(hall);
        if (sign == null) {
            throw new IllegalArgumentException("Зала " + hall + " в доме нет");
        }
        return sign;
    }
}
