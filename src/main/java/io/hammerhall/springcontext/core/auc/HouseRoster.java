package io.hammerhall.springcontext.core.auc;

/**
 * Распорядок дома: что открыто и кто за него отвечает.
 */
public interface HouseRoster {

    /** Сколько залов открыто сейчас. */
    int openHalls();

    /** Кто дежурит сейчас: {@code Анна Ильина}. */
    String onDuty();
}
