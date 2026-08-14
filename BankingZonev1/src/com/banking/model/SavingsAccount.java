package com.banking.model;

/**
 * INHERITANCE: SavingsAccount "is-a" Account and reuses all of Account's
 * deposit/withdraw/balance logic for free — it only adds what's different.
 */
public class SavingsAccount extends Account {

    // Savings accounts have a fixed, relatively simple interest rate.
    private static final double INTEREST_RATE = 0.04; // 4% per annum

    public SavingsAccount(int accountId, double openingBalance) {
        super(accountId, openingBalance);
    }

    // OVERRIDING: same method signature as the abstract parent, different
    // implementation. This is what makes calculateInterest() polymorphic.
    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    @Override
    public String describe() {
        return "Savings " + super.describe();
    }
}
