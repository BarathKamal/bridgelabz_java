package com.bridgelabz.csv_problems;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Group CSV records by category and total a numeric column for each group.
 * Skip the header and preserve category encounter order.
 */
public class CsvGroupNumericTotals {
    // Add each row's numeric value to its category total.
    public static Map<String, Double> totalByCategory(String csv, int categoryColumn, int amountColumn) {
        if (categoryColumn < 0 || amountColumn < 0) throw new IllegalArgumentException("Column indices cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        Map<String, Double> totals = new LinkedHashMap<>();
        for (int index = 1; index < rows.length; index++) {
            if (rows[index].isBlank()) continue;
            String[] columns = rows[index].split(",", -1);
            if (Math.max(categoryColumn, amountColumn) >= columns.length) throw new IllegalArgumentException("Missing column at row " + (index + 1));
            totals.merge(columns[categoryColumn].trim(), Double.parseDouble(columns[amountColumn].trim()), Double::sum);
        }
        return totals;
    }

    // Demonstrate totaling sales by category.
    public static void main(String[] args) {
        System.out.println(totalByCategory("category,amount\nbooks,12\npens,3\nbooks,8", 0, 1));
    }
}
