package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Build a parameterized SELECT statement from a table and filter map.
 * Keep filter values separate from the SQL text.
 */
public class QueryBuilderPattern {
    // Build a parameterized SELECT statement from a table and filter map.
    public static java.util.List<String> build(String table, java.util.Map<String, Object> filters) {
        if (table == null || !table.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new IllegalArgumentException("Invalid table name");
                String where = filters.keySet().stream().map(key -> key + " = ?").collect(java.util.stream.Collectors.joining(" AND "));
                java.util.List<String> query = new java.util.ArrayList<>(); query.add("SELECT * FROM " + table + (where.isEmpty() ? "" : " WHERE " + where)); filters.values().forEach(value -> query.add(String.valueOf(value))); return query;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(build("orders", java.util.Map.of("status", "open", "customer_id", 42)));
    }
}
