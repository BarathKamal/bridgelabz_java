package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Sum numeric values from a selected zero-based CSV column.
 * Skip the first row as a header and reject malformed values.
 */
public class SumCsvColumn {
    // Add values in the selected CSV column after the header row.
    static double sumColumn(Path csvFile, int columnIndex) throws IOException {
        if (columnIndex < 0) throw new IllegalArgumentException("Column index cannot be negative");
        List<String> rows = Files.readAllLines(csvFile, StandardCharsets.UTF_8);
        double sum = 0;
        for (int row = 1; row < rows.size(); row++) {
            String[] columns = rows.get(row).split(",", -1);
            if (columnIndex >= columns.length) throw new IllegalArgumentException("Column is missing at row " + (row + 1));
            sum += Double.parseDouble(columns[columnIndex].trim());
        }
        return sum;
    }

    // Demonstrate summing a numeric column in a temporary CSV file.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("sales", ".csv");
        try {
            Files.writeString(file, "item,amount\nbook,12.5\npen,3.5");
            System.out.println(sumColumn(file, 1));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
