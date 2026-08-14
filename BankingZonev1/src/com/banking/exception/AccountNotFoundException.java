package com.banking.exception;

/**
 * CHECKED exception. Looking up a non-existent account ID is an expected
 * situation (user typos, stale data) that calling code must explicitly
 * handle — not something we want silently swallowed or crashing the app.
 */
public class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
