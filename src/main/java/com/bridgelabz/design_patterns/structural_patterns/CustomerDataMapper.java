package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Map a database row into a formatted customer display record.
 * Provide defaults for missing name and email fields.
 */
public class CustomerDataMapper {
    // Map a database row into a formatted customer display record.
    public static java.util.Map<String, String> toDisplayRecord(java.util.Map<String, String> row) {
        java.util.Map<String, String> result = new java.util.LinkedHashMap<>();
                result.put("displayName", row.getOrDefault("name", "Unknown")); result.put("contact", row.getOrDefault("email", "No email")); return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(toDisplayRecord(java.util.Map.of("name", "Asha", "email", "asha@example.com")));
    }
}
