package com.banking.model;

/**
 * Another subclass of Account, with a DIFFERENT interest rule.
 * This is the whole point of abstraction + polymorphism: the calling code
 * (see AccountService) never needs an if/else on "what type of account is
 * this" — it just calls account.calculateInterest() and the right logic
 * runs automatically.
 */
public class CurrentAccount extends Account {

    // Current (checking) accounts typically don't earn interest at all,
    // and often carry an overdraft facility instead. We keep it simple here.
    private static final double INTEREST_RATE = 0.0;

    public CurrentAccount(int accountId, double openingBalance) {
        super(accountId, openingBalance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    @Override
    public String describe() {
        return "Current " + super.describe();
    }
}
