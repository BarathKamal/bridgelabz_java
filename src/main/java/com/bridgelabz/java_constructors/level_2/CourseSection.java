package com.bridgelabz.java_constructors.level_2;

/**
 * Create course sections with either default or explicit capacity.
 * Use constructor chaining and prevent invalid section sizes.
 */
public class CourseSection {
    private final String courseCode; private final int capacity;

    // Create a section with an explicit enrollment capacity.
    public CourseSection(String courseCode, int capacity) { if (courseCode == null || courseCode.isBlank() || capacity <= 0) throw new IllegalArgumentException("Invalid section"); this.courseCode = courseCode; this.capacity = capacity; }
    // Create a section with the standard capacity of thirty students.
    public CourseSection(String courseCode) { this(courseCode, 30); }

    // Check whether the section has room for one more student.
    public boolean hasAvailableSeat(int enrolled) { return enrolled >= 0 && enrolled < capacity; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new CourseSection("CS301").hasAvailableSeat(20)); }
}
