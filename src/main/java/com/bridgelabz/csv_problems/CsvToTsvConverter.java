package com.bridgelabz.csv_problems;

/**
 * Convert simple comma-separated rows into tab-separated rows.
 * Preserve row order and leave an empty input unchanged.
 */
public class CsvToTsvConverter {
    // Replace each simple CSV field separator with a tab character.
    public static String convert(String csv) {
        String[] rows = csv.split("\\r?\\n", -1);
        for (int index = 0; index < rows.length; index++) rows[index] = String.join("\t", rows[index].split(",", -1));
        return String.join(System.lineSeparator(), rows);
    }

    // Demonstrate converting CSV text to TSV text.
    public static void main(String[] args) {
        System.out.println(convert("name,score\nAsha,90"));
    }
}
