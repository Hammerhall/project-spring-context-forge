package io.hammerhall.springcontext.core.air;

/**
 * Борт не ответил на вызов.
 */
public class NoAnswerException extends RuntimeException {

    /**
     * @param board     борт, который вызывали
     * @param frequency частота, на которой вызывали
     */
    public NoAnswerException(String board, String frequency) {
        super(board + " не отвечает на частоте " + frequency);
    }
}
