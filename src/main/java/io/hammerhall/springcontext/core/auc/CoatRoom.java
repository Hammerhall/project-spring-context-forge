package io.hammerhall.springcontext.core.auc;

/**
 * Гардероб дома.
 *
 * @param hooks сколько в нём крючков
 * @param guard кто сторожит пальто
 */
public record CoatRoom(int hooks, Guard guard) {
}
