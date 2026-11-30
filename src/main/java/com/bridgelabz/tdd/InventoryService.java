/**
 * Reduce stock only when enough units are available.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class InventoryService {
    // Reduce stock only when enough units are available.
    static int reserve(int stock, int requested) {
        if (stock < 0 || requested <= 0) throw new IllegalArgumentException("Invalid quantity");
                if (requested > stock) throw new IllegalStateException("Insufficient stock");
                return stock - requested;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(reserve(12, 5));
    }
}
