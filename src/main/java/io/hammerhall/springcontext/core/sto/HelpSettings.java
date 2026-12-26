package io.hammerhall.springcontext.core.sto;

/**
 * Что филиал написал о телефонах справочной у себя в файле. Строки нет — здесь {@code null}; строка есть, а после двоеточия
 * ничего — пустой текст.
 *
 * @param main   основной телефон
 * @param backup запасной
 * @param night  ночной
 */
public record HelpSettings(String main, String backup, String night) {
}
