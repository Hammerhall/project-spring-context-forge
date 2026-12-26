package io.hammerhall.springcontext.core.sto;

import java.util.List;

/** Резервы на складе: какая коробка кому отложена. */
public interface BoxReserves {

    /** Номера коробок, за которыми не пришли в срок; список — на эту минуту. */
    List<String> overdue();

    /**
     * Снять резерв: коробка снова в продаже.
     *
     * @throws RuntimeException если с коробкой что-то не так; резерв тогда остаётся
     */
    void release(String box);
}
