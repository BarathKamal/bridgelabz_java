package com.bridgelabz.java_classes_and_objects.level_1;

/**
 * Track the distinct dates when an employee attended work.
 * Count a date only once even when it is marked repeatedly.
 */
public class EmployeeAttendanceRecord {
    private final String employeeId; private final java.util.Set<java.time.LocalDate> dates = new java.util.HashSet<>();

    // Initialize this object's validated fields.
    public EmployeeAttendanceRecord(String employeeId) { if (employeeId == null || employeeId.isBlank()) throw new IllegalArgumentException("Employee id is required"); this.employeeId = employeeId; }

    // Record a date on which this employee attended work.
    public void markPresent(java.time.LocalDate date) { dates.add(date); }
    // Return the number of distinct attendance dates.
    public int attendanceDays() { return dates.size(); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { EmployeeAttendanceRecord record = new EmployeeAttendanceRecord("E104"); record.markPresent(java.time.LocalDate.of(2026, 12, 1)); System.out.println(record.attendanceDays()); }
}
