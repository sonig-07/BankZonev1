package com.banking.model;

/**
 * Enum instead of a raw String ("DEPOSIT", "WITHDRAW"...) because:
 * - Type safety: you cannot accidentally pass an invalid value like "DEPOSITT"
 * - The compiler catches typos, a String field never would
 * - You can use it directly in switch statements
 */
public enum TransactionType {
    DEPOSIT,
    WITHDRAW,
    TRANSFER
}
