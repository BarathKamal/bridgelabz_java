/**
 * Sum the totals of all orders in a collection.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class TotalOrderRevenue {
    static record Order(double total) {}
    // Sum the totals of all orders in a collection.
    static double revenue(java.util.List<Order> orders) {
        return orders.stream().mapToDouble(Order::total).sum();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(revenue(java.util.List.of(new Order(10.5), new Order(20.0))));
    }
}
