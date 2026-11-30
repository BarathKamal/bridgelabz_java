package com.bridgelabz.dsa_hashmap;

/*
Program to find the sub arrays that add up to zero in a given array using hashmap
 */

import java.util.*;

public class ZeroSumSubarray {
    public static List<int[]> findSubArrays(int[] arr) {
        List<int[]> subArrays = new ArrayList<>();

        // Hashmap initialization
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        // Starting element subarray handling
        map.put(0, new ArrayList<>(List.of(-1)));

        int prefixSum = 0;
        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            // adding index as value when prefix sum repeats
              if (map.containsKey(prefixSum)) {
                List<Integer> indices = map.get(prefixSum);
                indices.add(i);
                map.put(prefixSum, indices);
            }

            // creating a new prefix sum key
            else {
                List<Integer> indices = new ArrayList<>();
                indices.add(i);
                map.put(prefixSum, indices);
            }
        }

        // creating the subarrays from their index
        for (List<Integer> value : map.values()) {
            if (value.size() > 1) {
                for (int i = 0; i < value.size() - 1; i++) {
                    for (int j = i + 1; j < value.size(); j++) {
                        subArrays.add(Arrays.copyOfRange(arr, value.get(i) + 1, value.get(j) + 1));
                    }
                }
            }
        }

        return subArrays;
    }

    // method to display the subarrays
    public static void displaySubArrays(List<int[]> subArrays) {
        for (int[] subArray : subArrays) {
            System.out.println(Arrays.toString(subArray));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the total number of elements in the array: ");
        int noOfElements =  scanner.nextInt();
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

        // method invoking
        List<int[]> subArrays = findSubArrays(arr);
        displaySubArrays(subArrays);
    }
}
