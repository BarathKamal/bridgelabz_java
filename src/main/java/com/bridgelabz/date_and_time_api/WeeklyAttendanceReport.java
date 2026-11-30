
/*
 * Generate an employee attendance report by grouping attendance
 * dates according to their corresponding weekdays.
 */
package com.bridgelabz.date_and_time_api;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WeeklyAttendanceReport {

    static Map<DayOfWeek, Long> generateReport(List<LocalDate> attendanceDates) {

        // Group attendance dates by weekday and count each group
        return attendanceDates.stream()
                .collect(Collectors.groupingBy(
                        LocalDate::getDayOfWeek,
                        Collectors.counting()
                ));
    }

    public static void main(String[] args) {

        // Sample employee attendance dates
        List<LocalDate> attendanceDates = List.of(
                LocalDate.of(2026, 11, 23),
                LocalDate.of(2026, 11, 24),
                LocalDate.of(2026, 11, 25),
                LocalDate.of(2026, 11, 26),
                LocalDate.of(2026, 11, 23),
                LocalDate.of(2026, 11, 24),
                LocalDate.of(2026, 11, 27)
        );

        // Generate attendance report
        Map<DayOfWeek, Long> report = generateReport(attendanceDates);

        // Display attendance count for each weekday
        report.forEach((day, count) ->
                System.out.println(day + " : " + count + " employees")
        );
    }
}
