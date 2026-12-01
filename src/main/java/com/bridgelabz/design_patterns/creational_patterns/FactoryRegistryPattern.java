package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Create an object through a named factory registered in a map.
 * Return an error for names with no registered factory.
 */
public class FactoryRegistryPattern {
    // Create an object through a named factory registered in a map.
    public static String create(String type, java.util.Map<String, java.util.function.Supplier<String>> factories) {
        java.util.function.Supplier<String> factory = factories.get(type);
                if (factory == null) throw new IllegalArgumentException("Unknown factory: " + type);
                return factory.get();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(create("email", java.util.Map.of("email", () -> "EmailSender", "sms", () -> "SmsSender")));
    }
}
