package io.hammerhall.springcontext.support;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

/**
 * Работа закрытого теста в своём потоке: вызов, который ещё не вернулся, начатый запуск или начатая остановка. Поток —
 * фоновый, с загрузчиком приложения. Ждать — {@link #result()}, не сном.
 *
 * @param <T> итог работы
 */
public final class Pending<T> {

    static final Duration LIMIT = Duration.ofSeconds(5);

    private final String what;
    private final CompletableFuture<T> future = new CompletableFuture<>();
    private Thread thread;

    private Pending(String what) { this.what = what; }

    static <T> Pending<T> start(String what, ClassLoader loader, Supplier<T> work) {
        Pending<T> pending = new Pending<>(what);
        Thread thread = new Thread(() -> {
            try {
                pending.future.complete(work.get());
            } catch (Throwable e) {
                pending.future.completeExceptionally(e);
            }
        }, "check-" + what);
        thread.setDaemon(true);
        thread.setContextClassLoader(loader);
        pending.thread = thread;
        thread.start();
        return pending;
    }

    /** Уже закончилось — удачей или ошибкой. */
    public boolean finished() { return future.isDone(); }

    /** Закончилось или стоит: поток ждёт замка, ворот или чужой работы. */
    boolean settled() {
        return finished() || switch (thread.getState()) {
            case BLOCKED, WAITING, TIMED_WAITING, TERMINATED -> true;
            case NEW, RUNNABLE -> false;
        };
    }

    /** Дождаться итога; дольше пяти секунд — {@link AssertionError}. */
    public T result() {
        try {
            return future.get(LIMIT.toMillis(), TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            throw new AssertionError(what + ": не закончилось за " + LIMIT.toSeconds() + " с");
        } catch (ExecutionException e) {
            if (e.getCause() instanceof RuntimeException unchecked) {
                throw unchecked;
            }
            if (e.getCause() instanceof Error error) {
                throw error;
            }
            throw new IllegalStateException(e.getCause());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AssertionError(what + ": проверку прервали");
        }
    }
}
