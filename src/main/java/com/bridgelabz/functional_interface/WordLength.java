/**
 * Use a predicate to decide whether a word meets a minimum length.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class WordLength {
    // Use a predicate to decide whether a word meets a minimum length.
    static boolean hasMinimumLength(String word, int minimum) {
        return word != null && word.length() >= minimum;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(hasMinimumLength("bridge", 5));
    }
}
