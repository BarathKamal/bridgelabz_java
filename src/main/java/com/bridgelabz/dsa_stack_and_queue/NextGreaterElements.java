package com.bridgelabz.dsa_stack_and_queue;

/**
 * Find the next greater value to the right for every array position.
 * Use -1 when no greater value exists.
 */
public class NextGreaterElements {
    // Find the next greater value to the right for every array position.
    public static int[] nextGreater(int[] values) {
        int[] result = new int[values.length]; java.util.Arrays.fill(result, -1); java.util.Deque<Integer> indices = new java.util.ArrayDeque<>();
                for (int i = 0; i < values.length; i++) { while (!indices.isEmpty() && values[indices.peek()] < values[i]) result[indices.pop()] = values[i]; indices.push(i); }
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(nextGreater(new int[] {4, 5, 2, 10, 8})));
    }
}
