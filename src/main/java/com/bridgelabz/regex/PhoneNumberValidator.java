package com.bridgelabz.regex;

/**
 * Validate phone numbers with an optional country code and separators.
 * Require between ten and fifteen digits in the normalized value.
 */
public class PhoneNumberValidator {
    // Validate phone numbers with an optional country code and separators.
    public static boolean isValid(String phone) {
        if (phone == null || !phone.matches("\\+?[0-9 ()-]+")) return false;
                String digits = phone.replaceAll("\\D", "");
                return digits.length() >= 10 && digits.length() <= 15;
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isValid("+1 (415) 555-0132"));
    }
}
