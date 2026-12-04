package com.bridgelabz.csv_problems;

import java.util.ArrayList;
import java.util.List;

/**
 * Find one-based CSV row numbers whose field count differs from expected.
 * Count the header row when checking the entire input.
 */
public class CsvColumnCountValidator {
    // Return line numbers with a field count different from expectedCount.
    public static List<Integer> invalidRows(String csv, int expectedCount) {
        if (expectedCount < 0) throw new IllegalArgumentException("Expected count cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        List<Integer> invalid = new ArrayList<>();
        for (int index = 0; index < rows.length; index++) {
            if (!rows[index].isBlank() && rows[index].split(",", -1).length != expectedCount) invalid.add(index + 1);
        }
        return invalid;
    }

    // Demonstrate identifying CSV rows with a missing field.
    public static void main(String[] args) {
        System.out.println(invalidRows("name,age,city\nAsha,24,Pune\nDev,31", 3));
    }
}
