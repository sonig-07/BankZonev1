package com.banking.service;

/**
 * INTERFACE, not an abstract class, because UpiPayment and CardPayment
 * share NO common state or code — only a shared CONTRACT ("something that
 * can process a payment"). If they later needed shared fields/behavior,
 * an abstract class would make more sense. Also, a class can implement
 * multiple interfaces but extend only one class — interfaces are the
 * flexible choice for "can-do" capabilities.
 */
public interface PaymentService {
    void transfer(double amount);
}
