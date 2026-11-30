/**
 * Calculate an exponential retry delay capped by a maximum duration.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class RetryDelay {
    // Calculate an exponential retry delay capped by a maximum duration.
    static long delayMillis(int attempt, long baseMillis, long maximumMillis) {
        if (attempt < 0 || baseMillis < 0 || maximumMillis < 0) throw new IllegalArgumentException("Inputs cannot be negative");
                long delay = baseMillis;
                for (int i = 0; i < attempt && delay < maximumMillis; i++) delay = delay > maximumMillis / 2 ? maximumMillis : delay * 2;
                return Math.min(delay, maximumMillis);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(delayMillis(4, 100, 1000));
    }
}
