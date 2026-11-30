/**
 * Calculate the average salary grouped by department.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class DepartmentAverageSalary {
    static record Employee(String name, String department, double salary) {}
    // Calculate the average salary grouped by department.
    static java.util.Map<String, Double> averageSalary(java.util.List<Employee> employees) {
        return employees.stream().collect(java.util.stream.Collectors.groupingBy(Employee::department, java.util.stream.Collectors.averagingDouble(Employee::salary)));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(averageSalary(java.util.List.of(new Employee("Ana", "Sales", 50), new Employee("Bo", "Sales", 70))));
    }
}
