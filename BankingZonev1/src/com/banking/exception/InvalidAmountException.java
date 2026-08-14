package com.banking.exception;

/**
 * UNCHECKED exception (extends RuntimeException) on purpose.
 *
 * A negative or zero deposit/withdrawal amount indicates bad input that
 * should have been validated before it ever reached the service layer.
 * We don't want to force every single caller to wrap every call in a
 * try-catch for this — it should fail fast and loudly, like
 * IllegalArgumentException does in the JDK.
 */
public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}
