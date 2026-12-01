package com.bridgelabz.java_classes_and_objects.level_1;

/**
 * Track credit used on an account with a fixed credit limit.
 * Charge purchases only when they fit within available credit.
 */
public class CreditCardAccount {
    private final String lastFour; private final double creditLimit; private double balance;

    // Initialize this object's validated fields.
    public CreditCardAccount(String lastFour, double creditLimit) { if (lastFour == null || !lastFour.matches("[0-9]{4}") || creditLimit < 0) throw new IllegalArgumentException("Invalid card account"); this.lastFour = lastFour; this.creditLimit = creditLimit; }

    // Charge the account when sufficient credit is available.
    public boolean charge(double amount) { if (amount <= 0 || amount > availableCredit()) return false; balance += amount; return true; }
    // Return the credit limit minus the current balance.
    public double availableCredit() { return creditLimit - balance; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { CreditCardAccount card = new CreditCardAccount("4821", 500); card.charge(125); System.out.println(card.availableCredit()); }
}
