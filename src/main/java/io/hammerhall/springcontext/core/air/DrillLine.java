package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Учебная линия: вместо партнёра на ней отвечают то, что велели заранее, и считают звонки.
 */
public final class DrillLine implements PartnerLine {

    /** Партнёр не ответил. */
    public static final String SILENT = "молчит";

    /** Партнёр отказал. */
    public static final String REFUSED = "отказ";

    private List<String> replies = List.of(SILENT);
    private int calls;

    /**
     * Велеть, что будет на линии: первый звонок, второй, третий… Звонков больше, чем велено, — дальше повторяется
     * последнее. Счёт звонков начинается заново.
     */
    public synchronized void plan(String first, String... next) {
        List<String> plan = new ArrayList<>(List.of(first));
        plan.addAll(List.of(next));
        replies = List.copyOf(plan);
        calls = 0;
    }

    /** Сколько раз звонили с тех пор, как велели, что отвечать. */
    public synchronized int calls() {
        return calls;
    }

    @Override
    public synchronized String ask(String partner, String flight) {
        String reply = replies.get(Math.min(calls++, replies.size() - 1));
        return switch (reply) {
            case SILENT -> throw new PartnerSilentException(partner);
            case REFUSED -> throw new PartnerRefusedException(partner);
            default -> reply;
        };
    }
}
