package com.bridgelabz.java_classes_and_objects.level_2;

/**
 * Represent a student enrollment in a course section.
 * A student may enroll only when the course has remaining seats.
 */
public class CourseEnrollmentRecord {
    private final String student; private final String course; private final int capacity; private final java.util.Set<String> enrolled = new java.util.HashSet<>();

    // Initialize this object's validated fields.
    public CourseEnrollmentRecord(String student, String course, int capacity) { if (capacity < 0) throw new IllegalArgumentException("Capacity cannot be negative"); this.student = student; this.course = course; this.capacity = capacity; }

    // Add a student only when capacity permits enrollment.
    public boolean enroll(String studentId) { if (enrolled.contains(studentId)) return true; if (enrolled.size() >= capacity) return false; return enrolled.add(studentId); }
    // Return the course capacity not yet filled.
    public int remainingSeats() { return capacity - enrolled.size(); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { CourseEnrollmentRecord section = new CourseEnrollmentRecord("CS201", "Data Structures", 30); section.enroll("S-1"); System.out.println(section.remainingSeats()); }
}
