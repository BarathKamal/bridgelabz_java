package com.bridgelabz.dsa_hashmap;

/*
Program to check the existence of a pair of elements in a given array that add up to a
given sum target using hashset
 */

import java.util.HashSet;
import java.util.Scanner;

public class GivenSumPair {
    public static boolean checkExistence(int[] arr, int target) {
        // Hashset initialization
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            int requiredNum = target - num;

            // checking the required number in the hashset
            if (set.contains(requiredNum)) {
                return true;
            }

            // adding the required number to the hashset
            set.add(num);
        }

        return false;
    }

    // method to display the result
    public static void displayResult(boolean isExist) {
        if (isExist) {
            System.out.println("Pair with given target as sum exists!");
        }
        else {
            System.out.println("Pair with given target as sum does not exist!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the total number of elements in the array: ");
        int noOfElements = scanner.nextInt();
        scanner.nextLine();

        if (noOfElements == 0) {
            System.out.println("Empty Array!");
            return;
        }

        int[] arr = new int[noOfElements];

        System.out.println("Enter the elements one by one: ");
        for (int i = 0; i < noOfElements; i++) {
            int num = scanner.nextInt();
            arr[i] = num;
        }

        System.out.println("Enter the target: ");
        int target = scanner.nextInt();

        // method invoking
        boolean isExist = checkExistence(arr, target);
        displayResult(isExist);
    }
}
