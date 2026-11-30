/**
 * Return the top scoring students ordered from highest to lowest score.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class TopScoringStudents {
    static record Student(String name, int score) {}
    // Return the top scoring students ordered from highest to lowest score.
    static java.util.List<Student> topStudents(java.util.List<Student> students, int limit) {
        if (limit < 0) throw new IllegalArgumentException("Limit cannot be negative");
                return students.stream().sorted(java.util.Comparator.comparingInt(Student::score).reversed()).limit(limit).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(topStudents(java.util.List.of(new Student("Mia", 92), new Student("Noah", 85)), 1));
    }
}
