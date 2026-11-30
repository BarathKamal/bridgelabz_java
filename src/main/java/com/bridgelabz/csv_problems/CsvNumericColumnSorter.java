package com.bridgelabz.csv_problems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Sort simple CSV data rows by a numeric column in ascending order.
 * Keep the header at the beginning of the result.
 */
public class CsvNumericColumnSorter {
    // Sort data records by a numeric cell while preserving their text.
    public static List<String> sort(String csv, int columnIndex) {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        String[] rows = csv.split("\\r?\\n");
        List<String> result = new ArrayList<>();
        if (rows.length == 0) return result;
        result.add(rows[0]);
        List<String> data = new ArrayList<>();
        for (int index = 1; index < rows.length; index++) if (!rows[index].isBlank()) data.add(rows[index]);
        data.sort(Comparator.comparingDouble(row -> {
            String[] columns = row.split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Missing sort column");
            return Double.parseDouble(columns[columnIndex].trim());
        }));
        result.addAll(data);
        return result;
    }

    // Demonstrate sorting CSV records by their numeric score.
    public static void main(String[] args) {
        System.out.println(sort("name,score\nAna,82\nBo,74\nCal,91", 1));
    }
}
