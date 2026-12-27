package io.hammerhall.springcontext.core.sto;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

/** Что написано в интерфейсе отдела: его методы и готовые тела. */
public final class DeptPaper {

    private DeptPaper() {
    }

    /** Все методы, которые можно позвать у службы с этим интерфейсом: и его собственные, и те, что пришли от предков. */
    public static List<Method> methods(Class<?> dept) {
        return Arrays.stream(dept.getMethods()).filter(method -> !Modifier.isStatic(method.getModifiers())).toList();
    }

    /** Есть ли у метода готовое тело, написанное прямо в интерфейсе. */
    public static boolean ready(Method method) {
        return method.isDefault();
    }

    /**
     * Выполнить готовое тело.
     *
     * @param dept      сам отдел: служба, у которой позвали метод
     * @param method    метод с готовым телом
     * @param arguments доводы
     */
    public static Object run(Object dept, Method method, Object... arguments) throws Throwable {
        return InvocationHandler.invokeDefault(dept, method, arguments);
    }
}
