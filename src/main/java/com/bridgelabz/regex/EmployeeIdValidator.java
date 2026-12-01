package com.bridgelabz.regex;

/**
 * Check whether an employee ID has the form EMP followed by four digits.
 * Require uppercase letters and an exact full-string match.
 */
public class EmployeeIdValidator {
    // Check whether an employee ID has the form EMP followed by four digits.
    public static boolean isValid(String employeeId) {
        return employeeId != null && employeeId.matches("EMP-[0-9]{4}");
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isValid("EMP-0427"));
    }
}
