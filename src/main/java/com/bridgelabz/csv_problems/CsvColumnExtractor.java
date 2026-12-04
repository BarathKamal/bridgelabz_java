package com.bridgelabz.csv_problems;

import java.util.ArrayList;
import java.util.List;

/**
 * Extract all values from a zero-based column in simple CSV text.
 * Skip the header row and ignore blank records.
 */
public class CsvColumnExtractor {
    // Return values in the selected column from all data rows.
    public static List<String> extract(String csv, int columnIndex) {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        List<String> values = new ArrayList<>();
        for (int index = 1; index < rows.length; index++) {
            if (rows[index].isBlank()) continue;
            String[] columns = rows[index].split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Missing column at row " + (index + 1));
            values.add(columns[columnIndex].trim());
        }
        return values;
    }

    // Demonstrate extracting a column from CSV text.
    public static void main(String[] args) {
        System.out.println(extract("name,city\nAsha,Pune\nDev,Mumbai", 1));
    }
}
