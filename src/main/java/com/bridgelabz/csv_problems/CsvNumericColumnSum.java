package com.bridgelabz.csv_problems;

/**
 * Sum numeric values in a selected zero-based CSV column.
 * Skip the header row and reject missing or nonnumeric values.
 */
public class CsvNumericColumnSum {
    // Parse and sum numeric cells from the requested CSV column.
    public static double sum(String csv, int columnIndex) {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        double total = 0;
        for (int index = 1; index < rows.length; index++) {
            if (rows[index].isBlank()) continue;
            String[] columns = rows[index].split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Missing column at row " + (index + 1));
            total += Double.parseDouble(columns[columnIndex].trim());
        }
        return total;
    }

    // Demonstrate summing a numeric CSV column.
    public static void main(String[] args) {
        System.out.println(sum("item,price\nbook,12.5\npen,3.5", 1));
    }
}
