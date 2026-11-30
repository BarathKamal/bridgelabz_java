/**
 * Accept a booking only when it fits within remaining capacity.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class BookingCapacity {
    // Accept a booking only when it fits within remaining capacity.
    static int book(int capacity, int alreadyBooked, int requested) {
        if (capacity < 0 || alreadyBooked < 0 || requested <= 0 || alreadyBooked > capacity) throw new IllegalArgumentException("Invalid booking values");
                if (requested > capacity - alreadyBooked) throw new IllegalStateException("Capacity exceeded");
                return alreadyBooked + requested;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(book(40, 25, 10));
    }
}
