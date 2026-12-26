package io.hammerhall.springcontext.core.sto;

/**
 * Письмо водителю.
 *
 * @param meeting где и когда его ждут
 */
public record DriverLetter(String meeting) {

    /** Строка письма. */
    public String line() {
        return "Письмо водителю. Ждём вас: " + meeting;
    }
}
