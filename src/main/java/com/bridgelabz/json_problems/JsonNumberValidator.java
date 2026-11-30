package com.bridgelabz.json_problems;

import java.util.regex.Pattern;

/**
 * Check whether text follows the JSON number format.
 * Reject leading zeroes, plus signs, and incomplete exponents.
 */
public class JsonNumberValidator {
    private static final Pattern JSON_NUMBER = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?");

    // Return whether the complete input is a valid JSON number token.
    public static boolean isValid(String value) {
        return value != null && JSON_NUMBER.matcher(value).matches();
    }

    // Demonstrate checking valid and invalid JSON number text.
    public static void main(String[] args) {
        System.out.println(isValid("-12.5e2"));
        System.out.println(isValid("01"));
    }
}
