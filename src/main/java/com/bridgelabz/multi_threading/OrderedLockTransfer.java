/**
 * Transfer funds while locking accounts in a stable order to avoid deadlock.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class OrderedLockTransfer {
    static final class Account { final int id; int balance;
            // Create an account with an identifier and starting balance.
            Account(int id, int balance) { this.id = id; this.balance = balance; }
        }
    // Transfer funds while locking accounts in a stable order to avoid deadlock.
    static void transfer(Account from, Account to, int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
                Account first = from.id < to.id ? from : to; Account second = first == from ? to : from;
                synchronized (first) { synchronized (second) { if (from.balance < amount) throw new IllegalStateException("Insufficient funds"); from.balance -= amount; to.balance += amount; } }
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        Account a = new Account(1, 50);
        Account b = new Account(2, 10);
        transfer(a, b, 15);
        System.out.println("Balances: " + a.balance + ", " + b.balance);
    }
}
