/**
 * Remove duplicate numbers and return the remaining values in sorted order.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class UniqueSortedNumbers {
    // Remove duplicate numbers and return the remaining values in sorted order.
    static java.util.List<Integer> uniqueSorted(java.util.List<Integer> numbers) {
        return numbers.stream().distinct().sorted().toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(uniqueSorted(java.util.List.of(4, 2, 4, 1, 2, 3)));
    }
}
