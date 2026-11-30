package com.bridgelabz.dsa_hashmap;

/*
Program to find the longest consecutive sequence in an unsorted array
using hashset
 */

import java.util.HashSet;
import java.util.Scanner;

public class LongestConsecutiveSequence {
    public static int[] getArray() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the total number of elements in the array: ");
        int noOfElements =  scanner.nextInt();
        scanner.nextLine();

        if (noOfElements == 0) {
            System.out.println("Empty Array!");
            System.exit(0);
        }

        int[] arr = new int[noOfElements];

        System.out.println("Enter the elements one by one: ");
        for (int i = 0; i < noOfElements; i++) {
            int num = scanner.nextInt();
            arr[i] = num;
        }

        return arr;
    }

    public static int findLongestConsecutiveSequence(int[] arr) {
        // hashset initialization
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int lcsLength = Integer.MIN_VALUE;
        for (int num : arr) {
            if (!set.contains(num - 1)) {
                int curr = num;
                int csLength = 1;

                while (set.contains(curr + 1)) {
                    csLength++;
                    curr ++;
                }

                lcsLength = Math.max(lcsLength, csLength);
            }
        }

        return lcsLength;
    }

    // method to display output
    public static void displayOutput(int lcsLength) {
        System.out.println("Longest Consecutive Sequence Length: " + lcsLength);
    }

    public static void main(String[]args) {
        int[] arr = getArray();

        // method invoking
        int lcsLength = findLongestConsecutiveSequence(arr);
        displayOutput(lcsLength);
    }
}
