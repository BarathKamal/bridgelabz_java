/**
 * Validate that a password meets length and character requirements.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class PasswordValidator {
    // Validate that a password meets length and character requirements.
    static boolean isValid(String password) {
        return password != null && password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*[0-9].*");
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(isValid("Bridge123"));
    }
}
