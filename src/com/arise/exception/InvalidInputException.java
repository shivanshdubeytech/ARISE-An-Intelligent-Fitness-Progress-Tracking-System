package com.arise.exception;

/**
 * Unchecked exception thrown when domain or input validation fails.
 *
 * @version 1.0.0
 */
public class InvalidInputException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates an {@code InvalidInputException} with a descriptive error message.
     *
     * @param message explanation of the invalid input or domain constraint violation
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
