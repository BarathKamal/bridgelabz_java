package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Create a matching button and dialog label for a selected theme.
 * Reject theme names that are not supported by the factory.
 */
public class AbstractUiFactoryPattern {
    // Create a matching button and dialog label for a selected theme.
    public static java.util.List<String> createComponents(String theme) {
        return switch (theme.toLowerCase(java.util.Locale.ROOT)) { case "light" -> java.util.List.of("LightButton", "LightDialog"); case "dark" -> java.util.List.of("DarkButton", "DarkDialog"); default -> throw new IllegalArgumentException("Unsupported theme"); };
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(createComponents("dark"));
    }
}
