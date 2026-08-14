package com.banking.service;

public class CardPayment implements PaymentService {
    @Override
    public void transfer(double amount) {
        System.out.printf("Processing Card payment of %.2f...%n", amount);
    }
}
