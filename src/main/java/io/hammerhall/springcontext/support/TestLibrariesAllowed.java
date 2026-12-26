package io.hammerhall.springcontext.support;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Метка закрытого теста задачи на тест: решение зовёт AssertJ и библиотеки тестов Spring, сканер проверяющего сервиса
 * их пропускает (кроме рефлексивных входов AssertJ). Читается ПО ИМЕНИ; {@code RUNTIME} обязателен.
 *
 * <p>Лежит в {@code support/}, а не в {@code annotation/}: закрытый корпус выпуска оставляет из {@code annotation/}
 * только {@code ImperativeAllowed} ({@code scripts/prepare-closed.sh}), а этой метке нужно доехать до теста.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface TestLibrariesAllowed {
}
