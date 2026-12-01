package com.bridgelabz.java_classes_and_objects.level_2;

/**
 * Manage a wallet balance with deposit and payment operations.
 * Reject nonpositive deposits and payments larger than the balance.
 */
public class DigitalWalletAccount {
    private final String owner; private double balance;

    // Initialize this object's validated fields.
    public DigitalWalletAccount(String owner, double openingBalance) { if (openingBalance < 0) throw new IllegalArgumentException("Balance cannot be negative"); this.owner = owner; this.balance = openingBalance; }

    // Add a valid deposit to the wallet balance.
    public void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive"); balance += amount; }
    // Subtract a payment when the wallet has enough funds.
    public boolean pay(double amount) { if (amount <= 0 || amount > balance) return false; balance -= amount; return true; }
    // Return the current wallet balance.
    public double balance() { return balance; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { DigitalWalletAccount wallet = new DigitalWalletAccount("Asha", 80); wallet.pay(25); System.out.println(wallet.balance()); }
}
