package com.bridgelabz.json_problems;

import java.util.ArrayList;
import java.util.List;

/**
 * Collect string values associated with a key in JSON text.
 * Search nested objects as well as fields in the outer object.
 */
public class JsonStringValuesByKey {
    // Return decoded string values for every matching property name.
    public static List<String> find(String json, String fieldName) {
        List<String> values = new ArrayList<>();
        for (int[] range : JsonStringScanner.fieldValueRanges(json, fieldName)) {
            values.add(JsonStringScanner.decode(json, range[0], range[1]));
        }
        return values;
    }

    // Demonstrate finding repeated string values for a JSON key.
    public static void main(String[] args) {
        System.out.println(find("{\"city\":\"Pune\",\"office\":{\"city\":\"Delhi\"}}", "city"));
    }
}
