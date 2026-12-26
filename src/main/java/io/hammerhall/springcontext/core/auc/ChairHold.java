package io.hammerhall.springcontext.core.auc;

import java.time.Instant;

/**
 * Бронь на стул: гость вышел и скоро вернётся.
 *
 * @param chair какой стул: «ряд 3, стул 7»
 * @param since с какого момента его держат
 */
public record ChairHold(String chair, Instant since) {
}
