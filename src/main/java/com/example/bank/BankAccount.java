package com.example.bank;

public class BankAccount {
    private double balance;
    private final double overdraftLimit;

    public BankAccount(double initialBalance, double overdraftLimit) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
        this.balance = initialBalance;
        this.overdraftLimit = overdraftLimit;
    }

    public double getBalance() {
        return balance;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (balance - amount < -overdraftLimit) {
            throw new IllegalStateException("Insufficient funds: withdrawal exceeds overdraft limit");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("BankAccount{balance=%.2f, overdraftLimit=%.2f}", balance, overdraftLimit);
    }
}
