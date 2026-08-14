package com.banking.service;

import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.model.Account;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AccountService {

    // Map<Integer, Account>, not a List<Account>, because lookups happen
    // by accountId constantly (deposit, withdraw, transfer). A HashMap gives
    // O(1) average lookup by key; a List would force an O(n) linear search
    // every single time. This is a deliberate collection choice, not a
    // default habit.
    private final Map<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getAccountId(), account);
    }

    /**
     * Returns Optional<Account> instead of the Account itself (or null).
     *
     * Why: a null return forces every caller to remember to null-check, and
     * nothing in the method signature warns them the value might be absent.
     * Optional makes "this might not exist" part of the type itself, so the
     * compiler/IDE nudges the caller to handle the empty case explicitly
     * instead of risking a NullPointerException three calls later.
     */
    public Optional<Account> findById(int accountId) {
        return Optional.ofNullable(accounts.get(accountId));
    }

    /**
     * This is the version that THROWS when missing, for flows where "not
     * found" really is an error the caller must handle (e.g. deposit to a
     * specific account chosen by ID). findById() above is for flows where
     * "might not exist" is a normal, expected possibility to branch on.
     */
    private Account getOrThrow(int accountId) throws AccountNotFoundException {
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new AccountNotFoundException("No account found with ID: " + accountId);
        }
        return account;
    }

    public void deposit(int accountId, double amount) throws AccountNotFoundException {
        Account account = getOrThrow(accountId);
        account.deposit(amount); // throws InvalidAmountException (unchecked) if amount <= 0
    }

    public void withdraw(int accountId, double amount)
            throws AccountNotFoundException, InsufficientBalanceException {
        Account account = getOrThrow(accountId);
        account.withdraw(amount);
    }

    public void transfer(int fromAccountId, int toAccountId, double amount)
            throws AccountNotFoundException, InsufficientBalanceException {
        Account from = getOrThrow(fromAccountId);
        Account to = getOrThrow(toAccountId);
        // Withdraw first: if this throws (insufficient balance), the deposit
        // below never runs, so we never lose money out of thin air.
        from.withdraw(amount);
        to.deposit(amount);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    /**
     * STREAMS: filters accounts above a balance threshold.
     * Reads as a pipeline: take all accounts -> keep ones matching the
     * condition -> collect into a List. Compare this to writing a manual
     * for-loop with an if-check and a separate ArrayList.add() — streams
     * express the INTENT ("give me accounts above X") directly.
     */
    public List<Account> findAccountsAboveBalance(double threshold) {
        return accounts.values().stream()
                .filter(account -> account.getBalance() > threshold)
                .toList();
    }

    /** STREAMS: sum of every account balance in the bank, via mapToDouble + sum. */
    public double getTotalBankBalance() {
        return accounts.values().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
}
