package com.bridgelabz.dsa_sorting_algorithms;

/**
 * Sort strings by increasing length and then alphabetically.
 * Return a new list and leave the input unchanged.
 */
public class SortStringsByLength {
    // Sort strings by increasing length and then alphabetically.
    public static java.util.List<String> sort(java.util.List<String> words) {
        java.util.List<String> result = new java.util.ArrayList<>(words);
                result.sort(java.util.Comparator.comparingInt(String::length).thenComparing(java.util.Comparator.naturalOrder()));
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(sort(java.util.List.of("pear", "fig", "apple", "plum")));
    }
}
