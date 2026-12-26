package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Бланк договора: номер, имя дома, а дальше — оговорки, которые в него впишут.
 */
public class ContractForm {

    private final List<String> lines = new ArrayList<>();

    /**
     * Чистый бланк.
     *
     * @param house   имя дома: оно стоит под номером
     * @param numbers счёт договоров: у него бланк берёт свой номер
     */
    public ContractForm(String house, ContractNumbers numbers) {
        lines.add("Договор № " + numbers.next());
        lines.add(house);
    }

    /** Вписать оговорку. */
    public ContractForm clause(String text) {
        lines.add(text);
        return this;
    }

    /** Бланк целиком, строка за строкой. */
    public List<String> print() {
        return List.copyOf(lines);
    }
}
