package com.bridgelabz.regex;

/**
 * Validate an IPv4 address with four decimal octets.
 * Each octet must be between zero and 255 without extra leading zeroes.
 */
public class Ipv4AddressValidator {
    // Validate an IPv4 address with four decimal octets.
    public static boolean isValid(String address) {
        if (address == null || !address.matches("(?:0|[1-9][0-9]{0,2})(?:\\.(?:0|[1-9][0-9]{0,2})){3}")) return false;
                for (String part : address.split("\\.")) if (Integer.parseInt(part) > 255) return false;
                return true;
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isValid("192.168.1.10"));
    }
}
