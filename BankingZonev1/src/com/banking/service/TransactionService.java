package com.banking.service;

import com.banking.model.Transaction;
import com.banking.model.TransactionType;
import com.banking.util.FileUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class TransactionService {

    // List<Transaction>, not a Map, because transactions have no natural
    // unique key we look up by often — we mostly need them IN ORDER
    // (chronological history) or FILTERED (by account, by type). A List
    // preserves insertion order for free, which a HashMap does not.
    private final List<Transaction> transactions = new ArrayList<>();

    // AtomicInteger here is just a simple auto-incrementing ID generator;
    // it is NOT about thread-safety in this single-threaded console app —
    // a plain int counter would work identically here.
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Transaction record(int accountId, TransactionType type, double amount) {
        Transaction txn = new Transaction(idGenerator.getAndIncrement(), accountId, type, amount);
        transactions.add(txn);
        return txn;
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    /** STREAMS: filter transactions belonging to one account. */
    public List<Transaction> getTransactionsForAccount(int accountId) {
        return transactions.stream()
                .filter(t -> t.getAccountId() == accountId)
                .toList();
    }

    /** STREAMS: filter by transaction type, e.g. all WITHDRAWs. */
    public List<Transaction> getTransactionsByType(TransactionType type) {
        return transactions.stream()
                .filter(t -> t.getType() == type)
                .toList();
    }

    /** STREAMS: filter + sum combined — total amount withdrawn across the bank. */
    public double getTotalAmountByType(TransactionType type) {
        return transactions.stream()
                .filter(t -> t.getType() == type)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /** FILE HANDLING: delegate the actual writing to FileUtil (single responsibility). */
    public void exportToCsv(String filePath) {
        FileUtil.writeTransactionsToCsv(filePath, transactions);
    }
}
