package com.banking.exception;

/**
 * CHECKED exception (extends Exception, not RuntimeException) on purpose.
 *
 * Why checked here? Because insufficient balance is an EXPECTED, recoverable
 * business scenario, not a programming bug. The caller (e.g. the menu in Main)
 * should be forced by the compiler to handle it — maybe show the user a
 * message and let them try again, rather than crashing the app.
 *
 * Contrast this with InvalidAmountException, which we've made unchecked,
 * because passing a negative amount is a programmer error / bad input
 * validation upstream — not something we expect to routinely happen and
 * recover from at runtime.
 */
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
