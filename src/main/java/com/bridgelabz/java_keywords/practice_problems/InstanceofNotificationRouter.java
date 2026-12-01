package com.bridgelabz.java_keywords.practice_problems;

/**
 * Route notification objects to a readable channel description.
 * Use instanceof checks to handle several notification subtypes.
 */
public class InstanceofNotificationRouter {
    // Return the channel label for a supported notification object.
    public static String channel(Object notification) {
        if (notification instanceof Email email) return "Email to " + email.address();
        if (notification instanceof Sms sms) return "SMS to " + sms.number();
        return "Unsupported notification";
    }
    // Store an email destination for the routing example.
    record Email(String address) {}
    // Store a phone destination for the routing example.
    record Sms(String number) {}
    // Demonstrate routing two notification subtypes.
    public static void main(String[] args) { System.out.println(channel(new Email("team@example.com"))); }
}
