package io.hammerhall.springcontext.core.auc;

import java.util.regex.Pattern;
import org.springframework.core.convert.converter.Converter;

/**
 * Разборщик сумм: читает запись вроде {@code 10 000 ₽}.
 */
public class MoneyReader implements Converter<String, Money> {

    private static final Pattern SUM = Pattern.compile("\\d{1,3}( \\d{3})* ₽");

    /** Сумма, которая так записана. Записано иначе — ошибка. */
    @Override
    public Money convert(String text) {
        if (!SUM.matcher(text).matches()) {
            throw new IllegalArgumentException("Не похоже на сумму: " + text);
        }
        return Money.rubles(Long.parseLong(text.replaceAll("[ ₽]", "")));
    }
}
