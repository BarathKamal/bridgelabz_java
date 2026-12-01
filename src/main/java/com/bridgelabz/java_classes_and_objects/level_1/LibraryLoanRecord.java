package com.bridgelabz.java_classes_and_objects.level_1;

/**
 * Represent a book loan and determine whether it is overdue.
 * A loan is overdue only after its due date.
 */
public class LibraryLoanRecord {
    private final String title; private final java.time.LocalDate dueDate;

    // Initialize this object's validated fields.
    public LibraryLoanRecord(String title, java.time.LocalDate dueDate) { if (title == null || title.isBlank()) throw new IllegalArgumentException("Title is required"); this.title = title; this.dueDate = dueDate; }

    // Check whether the loan due date has passed.
    public boolean isOverdue(java.time.LocalDate today) { return today.isAfter(dueDate); }
    // Return the number of days until the due date.
    public long daysUntilDue(java.time.LocalDate today) { return java.time.temporal.ChronoUnit.DAYS.between(today, dueDate); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { LibraryLoanRecord loan = new LibraryLoanRecord("Clean Code", java.time.LocalDate.of(2026, 12, 10)); System.out.println(loan.isOverdue(java.time.LocalDate.now())); }
}
