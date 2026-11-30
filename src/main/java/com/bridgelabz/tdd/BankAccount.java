/**
 * Deposit and withdraw money while enforcing a nonnegative balance.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class BankAccount {
    // Deposit and withdraw money while enforcing a nonnegative balance.
    static final class Account { private double balance;
        // Create an account with a nonnegative starting balance.
        Account(double openingBalance) { if (openingBalance < 0) throw new IllegalArgumentException("Balance cannot be negative"); balance = openingBalance; }
        // Add a positive amount to the account balance.
        void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive"); balance += amount; }
        // Withdraw an affordable positive amount and return the new balance.
        double withdraw(double amount) { if (amount <= 0 || amount > balance) throw new IllegalArgumentException("Invalid withdrawal"); balance -= amount; return balance; }
    }
    // Apply a deposit and withdrawal and return the resulting balance.
    static double sampleBalance(double opening, double deposit, double withdrawal) {
        Account account = new Account(opening);
                account.deposit(deposit);
                return account.withdraw(withdrawal);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(sampleBalance(100, 50, 25));
    }
}
