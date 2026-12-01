package com.bridgelabz.java_object_modeling.practice_problems;

/**
 * Store grades for students in a course and calculate class averages.
 * Reject scores outside the zero-to-one-hundred range.
 */
public class UniversityGradeBook {
    private final java.util.Map<String, java.util.List<Integer>> grades = new java.util.HashMap<>();
    // Record a valid grade for a student.
    public void addGrade(String studentId, int score) { if (score < 0 || score > 100) throw new IllegalArgumentException("Score must be 0 through 100"); grades.computeIfAbsent(studentId, ignored -> new java.util.ArrayList<>()).add(score); }
    // Calculate a student's mean grade or return zero when none are stored.
    public double average(String studentId) { return grades.getOrDefault(studentId, java.util.List.of()).stream().mapToInt(Integer::intValue).average().orElse(0); }
    // Return how many students have at least one grade.
    public int studentCount() { return grades.size(); }
    // Demonstrate recording and summarizing grades.
    public static void main(String[] args) { UniversityGradeBook book = new UniversityGradeBook(); book.addGrade("S1", 85); book.addGrade("S1", 95); System.out.println(book.average("S1")); }
}
