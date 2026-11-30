/**
 * Calculate a factorial asynchronously and return its completed result.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class FutureFactorial {
    // Calculate a factorial asynchronously and return its completed result.
    static long factorialAsync(int number) {
        if (number < 0) throw new IllegalArgumentException("Number cannot be negative");
                var future = java.util.concurrent.CompletableFuture.supplyAsync(() -> { long value = 1; for (int i = 2; i <= number; i++) value = Math.multiplyExact(value, i); return value; });
                return future.join();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(factorialAsync(6));
    }
}
