package io.hammerhall.springcontext.core.sto;

import java.time.Duration;

/**
 * Служба и сколько времени приложение её создавало.
 *
 * @param name имя службы в приложении
 * @param took сколько времени ушло
 */
public record SlowService(String name, Duration took) {
}
