package com.bridgelabz.regex;

/**
 * Mask all but the final four digits of a card number.
 * Ignore spaces and hyphens when determining digit positions.
 */
public class MaskPaymentCard {
    // Mask all but the final four digits of a card number.
    public static String mask(String cardNumber) {
        String digits = cardNumber.replaceAll("\\D", "");
                if (digits.length() < 4) throw new IllegalArgumentException("Card number needs at least four digits");
                return "*".repeat(digits.length() - 4) + digits.substring(digits.length() - 4);
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(mask("4111-1111-2222-3456"));
    }
}
