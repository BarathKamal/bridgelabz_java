package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Borrow a resource from a pool or create one when the pool is empty.
 * Return the borrowed resource to the pool even if the operation fails.
 */
public class ReusableObjectPool {
    // Borrow a resource from a pool or create one when the pool is empty.
    public static <T, R> R use(java.util.Deque<T> pool, java.util.function.Supplier<T> factory, java.util.function.Function<T, R> operation) {
        T resource = pool.isEmpty() ? factory.get() : pool.removeFirst();
                try { return operation.apply(resource); } finally { pool.addLast(resource); }
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(ReusableObjectPool.<String, String>use(new java.util.ArrayDeque<>(), () -> "connection", value -> value.toUpperCase()));
    }
}
