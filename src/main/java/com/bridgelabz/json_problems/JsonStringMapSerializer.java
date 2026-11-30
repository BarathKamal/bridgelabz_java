package com.bridgelabz.json_problems;

import java.util.Map;
import java.util.StringJoiner;

/**
 * Serialize a map of string keys and values as a flat JSON object.
 * Escape quotes, slashes, and control characters in every string.
 */
public class JsonStringMapSerializer {
    // Convert all map entries into a valid flat JSON object string.
    public static String serialize(Map<String, String> values) {
        StringJoiner fields = new StringJoiner(",", "{", "}");
        values.forEach((key, value) -> fields.add(JsonStringEscaper.escape(key) + ":" + JsonStringEscaper.escape(value)));
        return fields.toString();
    }

    // Demonstrate serializing a flat object with string fields.
    public static void main(String[] args) {
        System.out.println(serialize(Map.of("name", "Asha", "city", "Pune")));
    }
}
