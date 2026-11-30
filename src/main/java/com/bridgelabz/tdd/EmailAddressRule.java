/**
 * Check an email address for a simple local-part and domain structure.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class EmailAddressRule {
    // Check an email address for a simple local-part and domain structure.
    static boolean isValid(String email) {
        return email != null && email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(isValid("person@example.com"));
    }
}
