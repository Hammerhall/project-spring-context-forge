package io.hammerhall.springcontext.core.air;

/**
 * Разборщик документов на стойке: знает один вид документа и умеет его прочитать.
 */
public interface DocReader {

    /** Слово на кнопке, которую нажимают для такого документа: {@code passport}. */
    String word();

    /** Прочитать документ с этим номером и ответить, что в нём. */
    String read(String number);
}
