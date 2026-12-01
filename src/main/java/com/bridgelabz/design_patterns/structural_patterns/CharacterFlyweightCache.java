package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Reuse a cached display object for repeated character symbols.
 * Create only one cached value for each distinct symbol.
 */
public class CharacterFlyweightCache {
    // Reuse a cached display object for repeated character symbols.
    public static java.util.List<String> render(java.util.List<String> symbols, java.util.Map<String, String> cache) {
        java.util.List<String> output = new java.util.ArrayList<>();
                for (String symbol : symbols) output.add(cache.computeIfAbsent(symbol, key -> "Glyph[" + key + "]"));
                return output;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(render(java.util.List.of("A", "B", "A"), new java.util.HashMap<>()));
    }
}
