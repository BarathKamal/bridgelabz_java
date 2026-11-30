package com.bridgelabz.json_problems;

import java.util.List;
import java.util.Optional;

/**
 * Extract a string value for a named field from a JSON object.
 * Return an empty optional when that field is missing or not a string.
 */
public class JsonStringFieldExtractor {
    // Return the first string value assigned to the requested JSON field.
    public static Optional<String> extract(String json, String fieldName) {
        List<int[]> ranges = JsonStringScanner.fieldValueRanges(json, fieldName);
        if (ranges.isEmpty()) return Optional.empty();
        int[] range = ranges.get(0);
        return Optional.of(JsonStringScanner.decode(json, range[0], range[1]));
    }

    // Demonstrate extracting a string property from JSON text.
    public static void main(String[] args) {
        System.out.println(extract("{\"name\":\"Asha\",\"age\":24}", "name"));
    }
}
