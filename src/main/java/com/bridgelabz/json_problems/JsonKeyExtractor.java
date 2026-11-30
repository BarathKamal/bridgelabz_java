package com.bridgelabz.json_problems;

import java.util.List;

/**
 * Extract property names from JSON objects at any nesting level.
 * Keep keys in the order they appear in the input text.
 */
public class JsonKeyExtractor {
    // Return decoded JSON property names in encounter order.
    public static List<String> extractKeys(String json) {
        return JsonStringScanner.keys(json);
    }

    // Demonstrate extracting keys from a nested JSON object.
    public static void main(String[] args) {
        System.out.println(extractKeys("{\"name\":\"Asha\",\"address\":{\"city\":\"Pune\"}}"));
    }
}
