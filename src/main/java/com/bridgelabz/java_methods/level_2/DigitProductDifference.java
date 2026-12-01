package com.bridgelabz.java_methods.level_2;

/**
 * Find the difference between the product and sum of an integer’s digits.
 * Use the absolute value when processing a negative integer.
 */
public class DigitProductDifference {
    // Find the difference between the product and sum of an integer’s digits.
    public static int difference(int number) {
        String digits = Integer.toString(Math.abs(number)); int sum = 0, product = 1;
                for (char digit : digits.toCharArray()) { int value = digit - '0'; sum += value; product *= value; }
                return product - sum;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(difference(234));
    }
}
