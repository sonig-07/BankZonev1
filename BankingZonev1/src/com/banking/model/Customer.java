package com.banking.model;

public class Customer {
    private final int customerId;
    private final String name;
    private final String email;

    public Customer(int customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%d, name=%s, email=%s]", customerId, name, email);
    }
}
