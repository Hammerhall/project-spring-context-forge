package io.hammerhall.springcontext.support;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Текст этой строки — файл проекта из {@code src/main/resources}: {@code @ResourceFile("application.yml")}. Решение — один
 * файл Java, поэтому настройки приложения пишутся строкой, а приложение читает их так же, как читало бы файл.
 *
 * <p>Можно: {@code application.yml}, {@code application-<профиль>.yml}, те же имена с {@code .properties}, свой файл
 * настроек для {@code @PropertySource} ({@code hall.properties}) и тексты сообщений {@code messages_ru.properties}.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ResourceFile {

    /** Путь файла от {@code src/main/resources}. */
    String value();
}
