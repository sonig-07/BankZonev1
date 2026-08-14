package com.banking.service;

public class UpiPayment implements PaymentService {
    @Override
    public void transfer(double amount) {
        System.out.printf("Processing UPI payment of %.2f...%n", amount);
    }
}
