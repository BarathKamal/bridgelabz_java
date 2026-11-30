package com.bridgelabz.csv_problems;

import java.util.OptionalDouble;

/**
 * Calculate the average of numeric values in a CSV column.
 * Return an empty optional when the file has no data records.
 */
public class CsvNumericColumnAverage {
    // Average numeric cells in a column while skipping the CSV header.
    public static OptionalDouble average(String csv, int columnIndex) {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        double total = 0;
        int count = 0;
        for (int index = 1; index < rows.length; index++) {
            if (rows[index].isBlank()) continue;
            String[] columns = rows[index].split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Missing column at row " + (index + 1));
            total += Double.parseDouble(columns[columnIndex].trim());
            count++;
        }
        return count == 0 ? OptionalDouble.empty() : OptionalDouble.of(total / count);
    }

    // Demonstrate averaging a numeric CSV column.
    public static void main(String[] args) {
        System.out.println(average("item,price\nbook,10\npen,4", 1));
    }
}
