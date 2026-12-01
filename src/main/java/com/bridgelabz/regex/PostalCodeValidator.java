package com.bridgelabz.regex;

/**
 * Validate a six-digit postal code that does not start with zero.
 * Allow surrounding whitespace but no internal separators.
 */
public class PostalCodeValidator {
    // Validate a six-digit postal code that does not start with zero.
    public static boolean isValid(String postalCode) {
        return postalCode != null && postalCode.trim().matches("[1-9][0-9]{5}");
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isValid("560001"));
    }
}
