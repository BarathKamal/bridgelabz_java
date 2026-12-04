package com.bridgelabz.csv_problems;

import java.util.Arrays;
import java.util.List;

/**
 * Read the column names from the first row of simple CSV text.
 * Trim surrounding spaces from each returned header.
 */
public class CsvHeaderReader {
    // Return the first CSV row as trimmed column names.
    public static List<String> readHeader(String csv) {
        String[] rows = csv.split("\\r?\\n", -1);
        if (rows.length == 0 || rows[0].isBlank()) return List.of();
        return Arrays.stream(rows[0].split(",", -1)).map(String::trim).toList();
    }

    // Demonstrate reading column names from CSV text.
    public static void main(String[] args) {
        System.out.println(readHeader("name,age,city\nAsha,24,Pune"));
    }
}
