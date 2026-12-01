package com.bridgelabz.lambda_expressions.practice_problems;

/**
 * Select passing students and list their names alphabetically.
 * Use predicates and comparators to express the stream operations.
 */
public class StudentScoreProcessor {
    // Hold an immutable student name and score for the stream exercise.
    record Student(String name, int score) {}
    // Select passing students and list their names alphabetically.
    public static java.util.List<String> passingNames(java.util.List<Student> students) {
        return students.stream().filter(student -> student.score() >= 50).map(Student::name).sorted().toList();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(passingNames(java.util.List.of(new Student("Mira", 83), new Student("Asha", 92), new Student("Dev", 45))));
    }
}
