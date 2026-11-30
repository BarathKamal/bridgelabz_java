/**
 * Update an inventory quantity with a unary operator while preventing negative stock.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class InventoryUpdate {
    // Update an inventory quantity with a unary operator while preventing negative stock.
    static int updateStock(int stock, java.util.function.IntUnaryOperator update) {
        int updated = update.applyAsInt(stock);
                if (updated < 0) throw new IllegalArgumentException("Stock cannot be negative");
                return updated;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(updateStock(7, quantity -> quantity - 2));
    }
}
