package com.bridgelabz.java_oop_core;

/**
 * Coordinate course enrollment, student records, and available seats.
 * Reject duplicate enrollments and courses that have reached capacity.
 */
public class OnlineLearningEnrollment {
    private final String courseName;
    private final int capacity;
    private final java.util.Set<String> students = new java.util.LinkedHashSet<>();
    // Create an online course with its maximum enrollment.
    public OnlineLearningEnrollment(String courseName, int capacity) { if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive"); this.courseName = courseName; this.capacity = capacity; }
    // Enroll a student when space is available and the id is new.
    public boolean enroll(String studentId) { if (students.contains(studentId) || students.size() >= capacity) return false; return students.add(studentId); }
    // Return the number of available course seats.
    public int seatsAvailable() { return capacity - students.size(); }
    // Demonstrate enrolling students in an online course.
    public static void main(String[] args) { OnlineLearningEnrollment course = new OnlineLearningEnrollment("Java", 2); course.enroll("S1"); System.out.println(course.seatsAvailable()); }
}
