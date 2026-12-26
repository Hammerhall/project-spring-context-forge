package io.hammerhall.springcontext.support;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.SimpleTriggerContext;

/**
 * Планировщик на ручных часах: приложение отдаёт ему работы по расписанию, а время двигает проверка. Работы идут в
 * потоке проверки, в свой срок и по порядку сроков; часы в этот миг показывают срок работы.
 *
 * <pre>{@code
 * ManualClock clock = ManualClock.at("2026-12-22T10:00:00Z");
 * HandSchedule schedule = new HandSchedule(clock);
 * try (var app = AppTask.of(Task.Config.class).clock(clock).schedule(schedule).start()) {
 *     schedule.pass(Duration.ofMinutes(3));
 *     assertEquals(3, rounds.size());
 * }
 * }</pre>
 *
 * <p>Ошибка работы, как у настоящего планировщика, следующих не отменяет; посмотреть — {@link #errors()}.
 */
public final class HandSchedule implements TaskScheduler, SchedulingConfigurer {

    private final ManualClock clock;
    private final List<Work> works = new ArrayList<>();
    private final List<Throwable> errors = new ArrayList<>();

    public HandSchedule(ManualClock clock) { this.clock = clock; }

    /** Прошло столько времени: все работы, чей срок наступил, сделаны. */
    public synchronized void pass(Duration time) {
        Instant end = clock.instant().plus(time);
        while (true) {
            Work work = works.stream().filter(w -> w.next != null && !w.next.isAfter(end))
                    .min(Comparator.comparing(w -> w.next)).orElse(null);
            if (work == null) {
                break;
            }
            if (work.next.isAfter(clock.instant())) {
                clock.set(work.next);
            }
            work.fire();
        }
        clock.set(end);
    }

    /** Когда сработает ближайшая работа; {@code null} — ничего не назначено. */
    public synchronized Instant next() {
        return works.stream().filter(w -> w.next != null).map(w -> w.next).min(Comparator.naturalOrder()).orElse(null);
    }

    /** Сколько работ стоит в расписании. */
    public synchronized int size() { return (int) works.stream().filter(w -> w.next != null).count(); }

    /** Ошибки работ — по порядку. */
    public synchronized List<Throwable> errors() { return List.copyOf(errors); }

    // ------------------------------------------------------------------ то, что зовёт Spring

    @Override public Clock getClock() { return clock; }

    /** Работы — сразу сюда: посредник Spring, который ищет планировщик по имени, считал бы первый срок по настоящим часам. */
    @Override public void configureTasks(ScheduledTaskRegistrar registrar) { registrar.setTaskScheduler(this); }

    @Override
    public ScheduledFuture<?> schedule(Runnable task, Trigger trigger) {
        SimpleTriggerContext history = new SimpleTriggerContext(clock);
        return add(new Work(task, trigger.nextExecution(history)) {
            @Override
            Instant after(Instant planned, Instant finished) {
                history.update(planned, planned, finished);
                return trigger.nextExecution(history);
            }
        });
    }

    @Override
    public ScheduledFuture<?> schedule(Runnable task, Instant startTime) {
        return add(new Work(task, startTime) {
            @Override Instant after(Instant planned, Instant finished) { return null; }
        });
    }

    @Override
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable task, Instant startTime, Duration period) {
        return add(new Work(task, startTime) {
            @Override Instant after(Instant planned, Instant finished) { return planned.plus(period); }
        });
    }

    @Override
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable task, Duration period) {
        return scheduleAtFixedRate(task, clock.instant(), period);
    }

    @Override
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable task, Instant startTime, Duration delay) {
        return add(new Work(task, startTime) {
            @Override Instant after(Instant planned, Instant finished) { return finished.plus(delay); }
        });
    }

    @Override
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable task, Duration delay) {
        return scheduleWithFixedDelay(task, clock.instant(), delay);
    }

    private synchronized Work add(Work work) {
        works.add(work);
        return work;
    }

    /** Одна работа в расписании. */
    private abstract class Work implements ScheduledFuture<Object> {

        private final Runnable task;
        private Instant next;
        private boolean cancelled;

        Work(Runnable task, Instant first) {
            this.task = task;
            this.next = first == null || !first.isBefore(clock.instant()) ? first : clock.instant();
        }

        /** Следующий срок; {@code null} — больше не нужно. */
        abstract Instant after(Instant planned, Instant finished);

        void fire() {
            Instant planned = next;
            try {
                task.run();
            } catch (Throwable e) {
                errors.add(e);
            }
            next = cancelled ? null : after(planned, clock.instant());
        }

        @Override public boolean cancel(boolean interrupt) { cancelled = true; next = null; return true; }
        @Override public boolean isCancelled() { return cancelled; }
        @Override public boolean isDone() { return next == null; }
        @Override public Object get() { return null; }
        @Override public Object get(long timeout, TimeUnit unit) { return null; }

        @Override
        public long getDelay(TimeUnit unit) {
            return next == null ? 0 : unit.convert(Duration.between(clock.instant(), next));
        }

        @Override public int compareTo(Delayed other) { return Long.compare(getDelay(TimeUnit.NANOSECONDS), other.getDelay(TimeUnit.NANOSECONDS)); }
    }
}
