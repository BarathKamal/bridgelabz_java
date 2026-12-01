package com.bridgelabz.exception_handling.practice_problems_1;

/**
 * Transfer money only when the amount and balance are valid.
 * Reject negative amounts and insufficient funds with exceptions.
 */
public class BankTransferValidation {
    // Transfer money only when the amount and balance are valid.
    static double transfer(double balance, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Transfer must be positive");
                if (amount > balance) throw new IllegalStateException("Insufficient balance");
                return balance - amount;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(transfer(500, 125)); }
}
