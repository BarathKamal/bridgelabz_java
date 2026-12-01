package com.bridgelabz.dsa_stack_and_queue;

/**
 * Check whether pushed and popped values form a valid stack sequence.
 * Assume each sequence contains the same number of values.
 */
public class ValidateStackSequences {
    // Check whether pushed and popped values form a valid stack sequence.
    public static boolean isValid(int[] pushed, int[] popped) {
        if (pushed.length != popped.length) return false; java.util.Deque<Integer> stack = new java.util.ArrayDeque<>(); int next = 0;
                for (int value : pushed) { stack.push(value); while (!stack.isEmpty() && next < popped.length && stack.peek() == popped[next]) { stack.pop(); next++; } }
                return stack.isEmpty();
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(isValid(new int[] {1, 2, 3, 4, 5}, new int[] {4, 5, 3, 2, 1}));
    }
}
