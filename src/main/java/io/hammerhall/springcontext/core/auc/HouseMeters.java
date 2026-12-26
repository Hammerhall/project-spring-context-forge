package io.hammerhall.springcontext.core.auc;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Счётчики продаж: сколько лотов продал каждый отдел. Счётчики живописи и часов заводит сразу, остальные — когда отдел
 * продал первый лот.
 */
public class HouseMeters {

    private final MeterRegistry charts;
    private final Map<String, Counter> sold = new ConcurrentHashMap<>();

    /** Счётчики в этом реестре. */
    public HouseMeters(MeterRegistry charts) {
        this.charts = charts;
        counter("art");
        counter("clocks");
    }

    /** Отдел продал лот. */
    public void lotSold(String department) {
        counter(department).increment();
    }

    private Counter counter(String department) {
        return sold.computeIfAbsent(department, name -> charts.counter("lots.sold", "dept", name));
    }
}
