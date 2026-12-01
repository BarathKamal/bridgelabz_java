package com.bridgelabz.dsa_stack_and_queue;

/**
 * Build a stack that can return its minimum value in constant time.
 * Support push, pop, top, and minimum-value operations.
 */
public class MinStack {
    static final class MinStackState { private final java.util.Deque<Integer> values = new java.util.ArrayDeque<>(); private final java.util.Deque<Integer> minima = new java.util.ArrayDeque<>();
        // Push a value and record it when it becomes a new minimum.
        void push(int value) { values.push(value); if (minima.isEmpty() || value <= minima.peek()) minima.push(value); }
        // Remove and return the top value from the stack.
        int pop() { int value = values.pop(); if (value == minima.peek()) minima.pop(); return value; }
        // Return the current top value.
        int top() { return values.peek(); }
        // Return the smallest value currently stored.
        int minimum() { return minima.peek(); }
    }
    // Demonstrate the constant-time minimum operation.
    static int sampleMinimum() { MinStackState stack = new MinStackState(); stack.push(4); stack.push(2); stack.push(5); return stack.minimum(); }

    // Run the minimum-stack example.
    public static void main(String[] args) { System.out.println(sampleMinimum()); }
}
