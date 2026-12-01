package com.bridgelabz.java_inheritance.practice_problems;

/**
 * Extend a bank account with a monthly interest operation.
 * Keep balance updates encapsulated in the account hierarchy.
 */
public class BonusSavingsAccount {
    // Store a balance and provide shared account operations.
    static class Account {
        private double balance;
        // Open an account with a nonnegative starting balance.
        Account(double balance) { if (balance < 0) throw new IllegalArgumentException("Balance cannot be negative"); this.balance = balance; }
        // Return the current account balance.
        double balance() { return balance; }
        // Add a positive deposit to the account.
        void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive"); balance += amount; }
        // Add interest calculated by a specialized savings account.
        void addInterest(double amount) { balance += amount; }
    }
    // Specialize the base account with a monthly interest rate.
    static class SavingsAccount extends Account {
        private final double monthlyRate;
        // Create a savings account with a monthly rate.
        SavingsAccount(double balance, double monthlyRate) { super(balance); if (monthlyRate < 0) throw new IllegalArgumentException("Rate cannot be negative"); this.monthlyRate = monthlyRate; }
        // Apply one month of interest to the current balance.
        void applyMonthlyInterest() { addInterest(balance() * monthlyRate / 100.0); }
    }
    // Demonstrate inherited deposits and specialized interest.
    public static void main(String[] args) { SavingsAccount account = new SavingsAccount(1000, 1); account.deposit(100); account.applyMonthlyInterest(); System.out.println(account.balance()); }
}
