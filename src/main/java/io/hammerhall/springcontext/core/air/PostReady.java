package io.hammerhall.springcontext.core.air;

/**
 * Отклик поста: у него для этого рейса всё готово.
 *
 * @param flight рейс: {@code SU-20}
 * @param post   кто отозвался
 */
public record PostReady(String flight, ReadyPost post) {
}
