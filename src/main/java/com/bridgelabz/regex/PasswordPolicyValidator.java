package com.bridgelabz.regex;

/**
 * Check that a password has length, case, digit, and symbol variety.
 * Require at least eight characters and one of each category.
 */
public class PasswordPolicyValidator {
    // Check that a password has length, case, digit, and symbol variety.
    public static boolean isStrong(String password) {
        return password != null && password.length() >= 8 && password.matches(".*[a-z].*") && password.matches(".*[A-Z].*") && password.matches(".*[0-9].*") && password.matches(".*[^A-Za-z0-9].*");
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isStrong("Bridge#2026"));
    }
}
