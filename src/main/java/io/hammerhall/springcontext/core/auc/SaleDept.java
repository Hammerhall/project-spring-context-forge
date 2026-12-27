package io.hammerhall.springcontext.core.auc;

/**
 * Отдел продаж дома: монеты, книги, мебель, живопись.
 */
public interface SaleDept {

    /** Продать лот. Ответ — цена, за которую он ушёл; не продали — ошибка. */
    Money sell(String lot);

    /** Прикинуть, сколько лот может стоить. */
    Money estimate(String lot);
}
