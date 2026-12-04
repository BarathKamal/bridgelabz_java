package com.bridgelabz.csv_problems;

/**
 * Count data records in simple CSV text after its header row.
 * Ignore blank lines and return zero when no data rows are present.
 */
public class CsvRecordCounter {
    // Count nonblank CSV rows after the first header row.
    public static int countRecords(String csv) {
        String[] rows = csv.split("\\r?\\n");
        int count = 0;
        for (int index = 1; index < rows.length; index++) {
            if (!rows[index].isBlank()) count++;
        }
        return count;
    }

    // Demonstrate counting CSV data records.
    public static void main(String[] args) {
        System.out.println(countRecords("id,name\n1,Ana\n2,Bo\n"));
    }
}
