package com.bridgelabz.json_problems;

import java.util.List;

/**
 * Replace a named string field value in JSON text.
 * Return the original input when the field is missing or not a string.
 */
public class JsonStringFieldReplacer {
    // Replace the first matching string value with a properly escaped value.
    public static String replace(String json, String fieldName, String value) {
        List<int[]> ranges = JsonStringScanner.fieldValueRanges(json, fieldName);
        if (ranges.isEmpty()) return json;
        int[] range = ranges.get(0);
        return json.substring(0, range[0]) + JsonStringEscaper.escape(value) + json.substring(range[1] + 1);
    }

    // Demonstrate replacing a string field in JSON text.
    public static void main(String[] args) {
        System.out.println(replace("{\"name\":\"Asha\"}", "name", "Mira"));
    }
}
