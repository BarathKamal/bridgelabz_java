package com.bridgelabz.generics;

/**
 * Implement a last-in-first-out stack for any reference type.
 * Support push, pop, and empty checks with type safety.
 */
public class GenericStack {
    // Demonstrate pushing and popping generic values.
    static final class Stack<T> { private final java.util.List<T> values = new java.util.ArrayList<>();
        // Add an item to the top of the stack.
        void push(T value) { values.add(value); }
        // Remove and return the top item, or throw when empty.
        T pop() { if (values.isEmpty()) throw new java.util.NoSuchElementException("Stack is empty"); return values.remove(values.size() - 1); }
        // Return whether the stack has no items.
        boolean isEmpty() { return values.isEmpty(); }
    }
    // Demonstrate that the stack returns the most recently pushed integer.
    static int popTopInteger() {
        Stack<Integer> stack = new Stack<>(); stack.push(10); stack.push(20); return stack.pop();
    }

    // Run the stack example and print its top value.
    public static void main(String[] args) { System.out.println(popTopInteger()); }
}
