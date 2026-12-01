package com.bridgelabz.java_object_modeling.practice_problems;

/**
 * Model a restaurant bill with item quantities and a service charge.
 * Calculate the final amount from the order’s line items.
 */
public class RestaurantOrderBill {
    private final java.util.Map<String, Double> items = new java.util.LinkedHashMap<>();
    // Add or replace a menu item's quantity and unit price.
    public void addItem(String name, double unitPrice, int quantity) { if (unitPrice < 0 || quantity <= 0) throw new IllegalArgumentException("Invalid item"); items.put(name, unitPrice * quantity); }
    // Return the sum of all item totals.
    public double subtotal() { return items.values().stream().mapToDouble(Double::doubleValue).sum(); }
    // Calculate a final total with a percentage service charge.
    public double total(double servicePercent) { if (servicePercent < 0) throw new IllegalArgumentException("Charge cannot be negative"); return subtotal() * (1 + servicePercent / 100.0); }
    // Demonstrate adding menu items and calculating a bill.
    public static void main(String[] args) { RestaurantOrderBill bill = new RestaurantOrderBill(); bill.addItem("Soup", 5, 2); bill.addItem("Tea", 2, 1); System.out.println(bill.total(10)); }
}
