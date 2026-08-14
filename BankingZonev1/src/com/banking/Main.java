package com.banking;

import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.model.TransactionType;
import com.banking.service.AccountService;
import com.banking.service.CardPayment;
import com.banking.service.PaymentService;
import com.banking.service.TransactionService;
import com.banking.service.UpiPayment;
import com.banking.util.InputUtil;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final AccountService accountService = new AccountService();
    private static final TransactionService transactionService = new TransactionService();
    private static int nextAccountId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputUtil input = new InputUtil(scanner);

        seedDemoData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = input.readInt("Choose an option: ");

            switch (choice) {
                case 1 -> openAccount(input);
                case 2 -> deposit(input);
                case 3 -> withdraw(input);
                case 4 -> transfer(input);
                case 5 -> viewAllAccounts();
                case 6 -> viewAccountsAboveBalance(input);
                case 7 -> viewTransactionHistory(input);
                case 8 -> viewInterestForAllAccounts();
                case 9 -> exportTransactions(input);
                case 10 -> demoPaymentInterfaces(input);
                case 0 -> running = false;
                default -> System.out.println("Invalid option, try again.");
            }
            System.out.println();
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("===== Banking Zone =====");
        System.out.println("1. Open new account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer between accounts");
        System.out.println("5. View all accounts");
        System.out.println("6. View accounts above a balance");
        System.out.println("7. View transaction history for an account");
        System.out.println("8. View interest for all accounts (polymorphism demo)");
        System.out.println("9. Export all transactions to CSV");
        System.out.println("10. Demo payment interfaces (UPI/Card)");
        System.out.println("0. Exit");
    }

    private static void openAccount(InputUtil input) {
        String type = input.readString("Account type - (S)avings or (C)urrent: ").toUpperCase();
        double opening = input.readDouble("Opening balance: ");

        Account account = type.startsWith("S")
                ? new SavingsAccount(nextAccountId, opening)
                : new CurrentAccount(nextAccountId, opening);

        accountService.addAccount(account);
        System.out.println("Opened: " + account.describe());
        nextAccountId++;
    }

    private static void deposit(InputUtil input) {
        int id = input.readInt("Account ID: ");
        double amount = input.readDouble("Amount to deposit: ");
        try {
            accountService.deposit(id, amount);
            transactionService.record(id, TransactionType.DEPOSIT, amount);
            System.out.println("Deposit successful.");
        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // Note: InvalidAmountException is unchecked, so it's not caught here.
        // It will propagate up and crash with a clear stack trace on bad
        // input, which is intentional for a programmer-error class of bug.
    }

    private static void withdraw(InputUtil input) {
        int id = input.readInt("Account ID: ");
        double amount = input.readDouble("Amount to withdraw: ");
        try {
            accountService.withdraw(id, amount);
            transactionService.record(id, TransactionType.WITHDRAW, amount);
            System.out.println("Withdrawal successful.");
        } catch (AccountNotFoundException | InsufficientBalanceException e) {
            // Multi-catch: both exceptions are handled identically here
            // (just show the message), so one catch block covers both
            // instead of duplicating the same body twice.
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void transfer(InputUtil input) {
        int fromId = input.readInt("From account ID: ");
        int toId = input.readInt("To account ID: ");
        double amount = input.readDouble("Amount to transfer: ");
        try {
            accountService.transfer(fromId, toId, amount);
            transactionService.record(fromId, TransactionType.TRANSFER, amount);
            System.out.println("Transfer successful.");
        } catch (AccountNotFoundException | InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllAccounts() {
        System.out.println("--- All Accounts ---");
        for (Account account : accountService.getAllAccounts()) {
            System.out.println(account.describe());
        }
    }

    private static void viewAccountsAboveBalance(InputUtil input) {
        double threshold = input.readDouble("Show accounts with balance above: ");
        List<Account> results = accountService.findAccountsAboveBalance(threshold);
        if (results.isEmpty()) {
            System.out.println("No accounts above that balance.");
        }
        results.forEach(account -> System.out.println(account.describe()));
    }

    private static void viewTransactionHistory(InputUtil input) {
        int id = input.readInt("Account ID: ");

        // Optional in action: we check the account exists before showing
        // history, WITHOUT a try-catch — Optional lets us branch cleanly.
        Optional<Account> account = accountService.findById(id);
        if (account.isEmpty()) {
            System.out.println("No such account.");
            return;
        }

        List<Transaction> history = transactionService.getTransactionsForAccount(id);
        if (history.isEmpty()) {
            System.out.println("No transactions yet for this account.");
        }
        history.forEach(System.out::println);
    }

    private static void viewInterestForAllAccounts() {
        System.out.println("--- Interest (Savings earns 4%, Current earns 0%) ---");
        // POLYMORPHISM: this loop never checks "is this a SavingsAccount or
        // CurrentAccount" — calling calculateInterest() on the Account
        // reference automatically runs the correct subclass's version.
        for (Account account : accountService.getAllAccounts()) {
            System.out.printf("Account %d -> interest: %.2f%n", account.getAccountId(), account.calculateInterest());
        }
    }

    private static void exportTransactions(InputUtil input) {
        String path = input.readString("File path to export to (e.g. data/transactions.csv): ");
        transactionService.exportToCsv(path);
    }

    private static void demoPaymentInterfaces(InputUtil input) {
        double amount = input.readDouble("Amount to pay: ");
        String method = input.readString("Method - (U)pi or (C)ard: ").toUpperCase();

        // INTERFACE polymorphism: same reference type (PaymentService),
        // different concrete implementation chosen at runtime.
        PaymentService paymentService = method.startsWith("U") ? new UpiPayment() : new CardPayment();
        paymentService.transfer(amount);
    }

    /** Seeds a couple of accounts so the menu has something to show immediately. */
    private static void seedDemoData() {
        Account savings = new SavingsAccount(nextAccountId++, 5000);
        Account current = new CurrentAccount(nextAccountId++, 15000);
        accountService.addAccount(savings);
        accountService.addAccount(current);
        System.out.println("Seeded demo accounts:");
        System.out.println(" " + savings.describe());
        System.out.println(" " + current.describe());
        System.out.println();
    }
}
