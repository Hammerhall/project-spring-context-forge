package io.hammerhall.springcontext.support;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.classfile.AnnotationElement;
import java.lang.classfile.AnnotationValue;
import java.lang.classfile.ClassFile;
import java.lang.classfile.attribute.RuntimeVisibleAnnotationsAttribute;
import java.lang.constant.ClassDesc;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.context.annotation.Bean;

/**
 * Описание класса закрытого теста — для поиска по пакету. Spring читает найденный класс не отражением, а из файла, а
 * закрытые тесты живут в памяти и файлов не отдают. Поэтому файл собран здесь: имя, предок, интерфейсы и пометки
 * над классом. Кода в нём нет: сам класс отдаёт загрузчик, который его знает.
 */
final class ClassOutline {

    private ClassOutline() {}

    static String path(Class<?> type) { return type.getName().replace('.', '/') + ".class"; }

    static byte[] of(Class<?> type) {
        if (Arrays.stream(type.getDeclaredMethods()).anyMatch(method -> method.isAnnotationPresent(Bean.class))) {
            throw new IllegalArgumentException("nearby(…) — для компонентов, а в " + type.getSimpleName() + " есть методы @Bean");
        }
        return ClassFile.of().build(desc(type), file -> {
            file.withFlags(type.getModifiers() & (ClassFile.ACC_PUBLIC | ClassFile.ACC_FINAL | ClassFile.ACC_ABSTRACT
                    | ClassFile.ACC_INTERFACE) | (type.isInterface() ? 0 : ClassFile.ACC_SUPER));
            if (type.getSuperclass() != null) {
                file.withSuperclass(desc(type.getSuperclass()));
            }
            file.withInterfaceSymbols(Arrays.stream(type.getInterfaces()).map(ClassOutline::desc).toList());
            List<java.lang.classfile.Annotation> marks = Arrays.stream(type.getDeclaredAnnotations())
                    .filter(ClassOutline::visible).map(ClassOutline::mark).toList();
            if (!marks.isEmpty()) {
                file.with(RuntimeVisibleAnnotationsAttribute.of(marks));
            }
        });
    }

    private static ClassDesc desc(Class<?> type) { return type.describeConstable().orElseThrow(); }

    private static boolean visible(Annotation annotation) {
        Retention retention = annotation.annotationType().getAnnotation(Retention.class);
        return retention != null && retention.value() == RetentionPolicy.RUNTIME;
    }

    private static java.lang.classfile.Annotation mark(Annotation annotation) {
        List<AnnotationElement> elements = new ArrayList<>();
        for (Method element : annotation.annotationType().getDeclaredMethods()) {
            try {
                element.setAccessible(true);
                elements.add(AnnotationElement.of(element.getName(), value(element.invoke(annotation))));
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new IllegalStateException(e);
            }
        }
        return java.lang.classfile.Annotation.of(desc(annotation.annotationType()), elements);
    }

    private static AnnotationValue value(Object value) {
        return switch (value) {
            case Class<?> type -> AnnotationValue.ofClass(desc(type));
            case Enum<?> constant -> AnnotationValue.ofEnum(desc(constant.getDeclaringClass()), constant.name());
            case Annotation nested -> AnnotationValue.ofAnnotation(mark(nested));
            case Object[] many -> AnnotationValue.ofArray(Arrays.stream(many).map(ClassOutline::value).toList());
            default -> AnnotationValue.of(value);              // число, строка, логическое и массивы чисел
        };
    }
}
