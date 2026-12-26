package io.hammerhall.springcontext.core.auc;

/**
 * Пропуск во двор: один дом — один пропуск.
 */
public class YardPass implements AutoCloseable {

    private final SharedYard yard;
    private final String house;

    YardPass(SharedYard yard, String house) {
        this.yard = yard;
        this.house = house;
    }

    /** Въехать во двор: {@code Дом Одина: въехал фургон}. Пропуск сдан или калитка заперта — ошибка. */
    public String enter(String what) {
        if (!yard.lets(house)) {
            throw new IllegalStateException(house + ": во двор не пускают");
        }
        return house + ": въехал " + what;
    }

    /** Сдать пропуск: дом больше двор не арендует и за него не платит. */
    public void giveBack() {
        yard.leave(house);
    }

    /** Запереть калитку. До утра во двор не въедет никто, у кого бы ни был пропуск. */
    @Override
    public void close() {
        yard.gate(false);
    }
}
