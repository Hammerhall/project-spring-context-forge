package io.hammerhall.springcontext.core.auc;

import org.springframework.core.convert.converter.Converter;

/**
 * Разборщик цен из старых книг: до 1998 года рубль был в тысячу раз мельче, и {@code 10 000 ₽} в старой книге — это
 * нынешние 10 ₽.
 */
public class ArchivePriceReader implements Converter<String, Money> {

    /** Сколько это в нынешних деньгах. */
    @Override
    public Money convert(String text) {
        return new Money(new MoneyReader().convert(text).kopecks() / 1000);
    }
}
