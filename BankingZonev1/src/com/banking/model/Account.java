package com.banking.model;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAmountException;

/**
 * ABSTRACT class, not a plain class or an interface.
 *
 * Why abstract and not plain? Because "Account" on its own is not a
 * complete, meaningful concept in a real bank — every real account is
 * EITHER a SavingsAccount OR a CurrentAccount, each with different
 * interest rules. We never want anyone to be able to write
 * `new Account(...)` directly.
 *
 * Why abstract class and not an interface? Because subclasses share real,
 * concrete state (balance, accountId, status) and behavior (deposit,
 * withdraw) — not just a method signature contract. Interfaces are for
 * "can-do" contracts (see PaymentService); abstract classes are for
 * "is-a" relationships with shared implementation.
 */
public abstract class Account {

    // private fields = ENCAPSULATION. Nothing outside this class can
    // directly mutate balance — it can only go through deposit()/withdraw(),
    // which enforce the business rules (no negative balances, etc).
    private final int accountId;
    private double balance;
    private AccountStatus status;

    protected Account(int accountId, double openingBalance) {
        this.accountId = accountId;
        this.balance = openingBalance;
        this.status = AccountStatus.ACTIVE;
    }

    public int getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive: " + amount);
        }
        this.balance += amount;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive: " + amount);
        }
        if (amount > this.balance) {
            throw new InsufficientBalanceException(
                    "Cannot withdraw " + amount + ". Available balance: " + this.balance);
        }
        this.balance -= amount;
    }

    /**
     * ABSTRACTION: every subclass MUST provide its own interest logic.
     * There is no sensible default "one size fits all" interest rate for
     * an Account in general — the concrete type decides.
     */
    public abstract double calculateInterest();

    /**
     * POLYMORPHISM in action: if you hold a variable of type Account and
     * call describe(), Java calls the OVERRIDDEN version from whichever
     * concrete subclass the object actually is at runtime — not this one.
     * See SavingsAccount/CurrentAccount for the @Override versions.
     */
    public String describe() {
        return String.format("Account[id=%d, balance=%.2f, status=%s]", accountId, balance, status);
    }
}
