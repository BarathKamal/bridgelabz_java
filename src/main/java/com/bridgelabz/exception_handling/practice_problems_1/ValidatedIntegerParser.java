package com.bridgelabz.exception_handling.practice_problems_1;

/**
 * Parse an integer and report invalid or out-of-range input clearly.
 * Return a result object that distinguishes success from failure.
 */
public class ValidatedIntegerParser {
    // Parse an integer and report invalid or out-of-range input clearly.
    static java.util.OptionalInt parse(String text) {
        try { return java.util.OptionalInt.of(Integer.parseInt(text.trim())); } catch (NumberFormatException exception) { return java.util.OptionalInt.empty(); }
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(parse(" 2048 ")); }
}
