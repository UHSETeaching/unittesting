package com.example.bank;

import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;
import net.jqwik.api.constraints.Positive;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountRandomTest {

    @Property
    void balanceNeverExceedsOverdraftLimit(
            @ForAll @DoubleRange(min = 0, max = 1000) double initialBalance,
            @ForAll @DoubleRange(min = 0, max = 500) double overdraftLimit,
            @ForAll @Positive double withdrawalAmount) {
        BankAccount account = new BankAccount(initialBalance, overdraftLimit);

        if (initialBalance - withdrawalAmount >= -overdraftLimit) {
            account.withdraw(withdrawalAmount);
            assertTrue(account.getBalance() >= -overdraftLimit,
                    "Balance should never be less than -overdraftLimit after a valid withdrawal");
        } else {
            assertThrows(IllegalStateException.class, () -> account.withdraw(withdrawalAmount),
                    "Overdraft limit violation should throw exception");
        }
    }

    @Property
    void depositIncreasesBalance(
            @ForAll @DoubleRange(min = 0, max = 1000) double initialBalance,
            @ForAll @DoubleRange(min = 0, max = 500) double overdraftLimit,
            @ForAll @Positive double depositAmount) {
        BankAccount account = new BankAccount(initialBalance, overdraftLimit);
        double oldBalance = account.getBalance();
        account.deposit(depositAmount);
        assertEquals(oldBalance + depositAmount, account.getBalance(), 0.001);
    }

    @Property
    void sequenceOfDepositsAndWithdrawals(
            @ForAll @DoubleRange(min = 100, max = 1000) double initialBalance,
            @ForAll @DoubleRange(min = 50, max = 200) double overdraftLimit,
            @ForAll("transactions") double transaction) {
        BankAccount account = new BankAccount(initialBalance, overdraftLimit);
        double oldBalance = account.getBalance();

        if (transaction > 0) {
            account.deposit(transaction);
            assertEquals(oldBalance + transaction, account.getBalance(), 0.001);
        } else if (transaction < 0) {
            double amount = Math.abs(transaction);
            if (oldBalance - amount >= -overdraftLimit) {
                account.withdraw(amount);
                assertEquals(oldBalance - amount, account.getBalance(), 0.001);
            } else {
                assertThrows(IllegalStateException.class, () -> account.withdraw(amount));
            }
        }
    }

    @Provide
    Arbitrary<Double> transactions() {
        return Arbitraries.doubles().between(-500.0, 500.0).filter(d -> Math.abs(d) > 0.01);
    }
}
