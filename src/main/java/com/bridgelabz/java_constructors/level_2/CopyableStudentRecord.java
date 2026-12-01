package com.bridgelabz.java_constructors.level_2;

/**
 * Create a student record from another record using a copy constructor.
 * Copy the mutable grades list so the two records remain independent.
 */
public class CopyableStudentRecord {
    private final String studentId; private final java.util.List<Integer> grades;

    // Create a record with a defensive copy of its grades.
    public CopyableStudentRecord(String studentId, java.util.List<Integer> grades) { this.studentId = studentId; this.grades = new java.util.ArrayList<>(grades); }
    // Copy a student record and its mutable grade list.
    public CopyableStudentRecord(CopyableStudentRecord source) { this(source.studentId, source.grades); }

    // Calculate the mean score for this student record.
    public double averageGrade() { return grades.stream().mapToInt(Integer::intValue).average().orElse(0); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { CopyableStudentRecord original = new CopyableStudentRecord("S1", java.util.List.of(88, 92)); System.out.println(new CopyableStudentRecord(original).averageGrade()); }
}
