package com.banking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Uses LocalDateTime (java.time, Java 8+) rather than the old
 * java.util.Date/Calendar because:
 * - LocalDateTime is IMMUTABLE (thread-safe by default, no accidental mutation)
 * - Its API is far clearer: no zero-indexed months, no mutable setters
 * - It's the modern standard; Date/Calendar are effectively legacy
 */
public class Transaction {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final int transactionId;
    private final int accountId;
    private final TransactionType type;
    private final double amount;
    private final LocalDateTime timestamp;

    public Transaction(int transactionId, int accountId, TransactionType type, double amount) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountId() {
        return accountId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /** Used when exporting to CSV. Kept as a plain method, not toString(),
     * so the console display format and the file format can differ. */
    public String toCsvRow() {
        return transactionId + "," + accountId + "," + type + "," + amount + "," + timestamp.format(FORMATTER);
    }

    @Override
    public String toString() {
        return String.format("[%s] Txn#%d | Account %d | %s | %.2f",
                timestamp.format(FORMATTER), transactionId, accountId, type, amount);
    }
}
