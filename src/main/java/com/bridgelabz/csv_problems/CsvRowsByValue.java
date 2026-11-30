package com.bridgelabz.csv_problems;

import java.util.ArrayList;
import java.util.List;

/**
 * Keep CSV data rows whose selected column equals a requested value.
 * Include the header in the returned CSV text when one exists.
 */
public class CsvRowsByValue {
    // Filter data rows by exact, trimmed equality in one column.
    public static List<String> filter(String csv, int columnIndex, String expected) {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        List<String> matches = new ArrayList<>();
        if (rows.length > 0 && !rows[0].isBlank()) matches.add(rows[0]);
        for (int index = 1; index < rows.length; index++) {
            if (rows[index].isBlank()) continue;
            String[] columns = rows[index].split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Missing column at row " + (index + 1));
            if (columns[columnIndex].trim().equals(expected)) matches.add(rows[index]);
        }
        return matches;
    }

    // Demonstrate filtering CSV rows by a column value.
    public static void main(String[] args) {
        System.out.println(filter("name,city\nAsha,Pune\nDev,Mumbai\nMira,Pune", 1, "Pune"));
    }
}
