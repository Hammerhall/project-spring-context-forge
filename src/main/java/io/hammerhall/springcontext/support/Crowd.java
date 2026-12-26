package io.hammerhall.springcontext.support;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;
import java.util.stream.IntStream;

/**
 * Толпа: несколько человек обращаются к приложению разом, каждый в своём потоке. С {@link Gate} видно, скольких
 * пустили:
 *
 * <pre>{@code
 * Crowd<String> guests = Crowd.of(5, i -> reception.appraise("L-" + i));
 * guests.awaitWaiting(gate, 3, "Пришли пятеро. Сколько внутри");   // трое вошли — этого дожидаются
 * guests.awaitSettled();                                             // остальные вошли бы, если их пускают
 * assertEquals(3, gate.waiting(), "Пришли пятеро. Сколько внутри");
 * gate.open();
 * guests.results();
 * }</pre>
 *
 * <p>Сначала ждите того, что обязано случиться: {@link #awaitWaiting}, {@link #awaitArrived}, {@link #awaitFinished}.
 * Одного {@link #awaitSettled} мало: поток, который уже разбудили, а ядра ему ещё не дали, выглядит стоящим, и на
 * занятой машине верное решение станет красным.
 *
 * @param <T> что получает каждый
 */
public final class Crowd<T> {

    private static final int MAX = 16;

    /** Столько все стоят на месте — значит, ждать больше некого. С запасом: на занятой машине ядра ждут долго. */
    private static final long STILL = Duration.ofSeconds(2).toNanos();

    private final List<Pending<T>> people;
    private final AtomicInteger entered;

    private Crowd(List<Pending<T>> people, AtomicInteger entered) {
        this.people = people;
        this.entered = entered;
    }

    /**
     * Впустить всех разом. Загрузчик потока — тот же, что у вызвавшего: под {@code SolutionLoader} это загрузчик решения.
     *
     * @param people сколько человек, не больше шестнадцати
     * @param work   что делает каждый; номер — с нуля
     */
    public static <T> Crowd<T> of(int people, IntFunction<T> work) {
        if (people < 1 || people > MAX) {
            throw new IllegalArgumentException("Толпа — от 1 до " + MAX + " человек: " + people);
        }
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger entered = new AtomicInteger();
        List<Pending<T>> all = IntStream.range(0, people).mapToObj(i -> Pending.start("человек " + (i + 1), loader, () -> {
            try {
                start.await();
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            entered.incrementAndGet();
            return work.apply(i);
        })).toList();
        start.countDown();
        return new Crowd<>(all, entered);
    }

    /**
     * Дождаться, пока все успокоятся: каждый начал и либо закончил, либо стоит — у ворот, у замка, в очереди. Нужно
     * перед проверкой «больше никто не вошёл», и только после того, как дождались тех, кто войти обязан.
     */
    public void awaitSettled() {
        long deadline = System.nanoTime() + Pending.LIMIT.toNanos();
        int calm = 0;
        while (calm < 5) {                                  // подряд, чтобы не принять за покой мгновенную заминку
            calm = settled() ? calm + 1 : 0;
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Толпа не успокоилась за " + Pending.LIMIT.toSeconds() + " с");
            }
            LockSupport.parkNanos(1_000_000);
        }
    }

    private boolean settled() {
        return entered.get() == people.size() && people.stream().allMatch(Pending::settled);
    }

    /**
     * Дождаться, пока у ворот встанут столько человек. Годится, когда до ворот доходят, не отпустив того, кто пришёл;
     * работу, которую оставили в фоне, ждут у самих ворот — {@link Gate#awaitWaiting}.
     *
     * @param about о чём проверка, словами задачи: эту строку увидит ученик
     */
    public void awaitWaiting(Gate gate, int count, String about) { await(gate::waiting, count, about); }

    /** Дождаться, пока до ворот за всё время дойдут столько человек — считая тех, кто уже прошёл. */
    public void awaitArrived(Gate gate, int count, String about) { await(gate::arrived, count, about); }

    /** Дождаться, пока закончат столько человек — удачей или ошибкой. */
    public void awaitFinished(int count, String about) { await(this::finished, count, about); }

    /** Ждать, пока есть кого: все ушли или давно стоят на месте — столько уже не наберётся. */
    private void await(IntSupplier now, int count, String about) {
        long started = System.nanoTime();
        long moved = started;
        while (now.getAsInt() < count) {
            long time = System.nanoTime();
            if (!settled()) {
                moved = time;
            }
            if (finished() == people.size() || time - moved > STILL || time - started > Pending.LIMIT.toNanos()) {
                int seen = now.getAsInt();                  // последний мог успеть между двумя взглядами
                if (seen < count) {
                    throw new AssertionError(about + " ==> ждали: " + count + ", дождались: " + seen);
                }
            }
            LockSupport.parkNanos(1_000_000);
        }
    }

    /** Сколько человек уже закончило — удачей или ошибкой. */
    public int finished() { return (int) people.stream().filter(Pending::finished).count(); }

    /** Дождаться всех; у кого ошибка — она и выйдет. В порядке номеров. */
    public List<T> results() { return people.stream().map(Pending::result).toList(); }
}
