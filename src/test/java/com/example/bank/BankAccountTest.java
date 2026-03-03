package com.example.bank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(100.0, 50.0);
    }

    @Test
    void testInitialBalance() {
        assertEquals(100.0, account.getBalance());
    }

    @Test
    void testDeposit() {
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance());
    }

    @Test
    void testWithdrawal() {
        account.withdraw(50.0);
        assertEquals(50.0, account.getBalance());
    }

    @Test
    void testWithdrawalIntoOverdraft() {
        account.withdraw(125.0);
        assertEquals(-25.0, account.getBalance());
    }

    @Test
    void testWithdrawalBeyondOverdraft() {
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            account.withdraw(151.0);
        });
        assertEquals("Insufficient funds: withdrawal exceeds overdraft limit", exception.getMessage());
    }

    @Test
    void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10.0));
    }
}
