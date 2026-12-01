package com.bridgelabz.java_keywords.practice_problems;

/**
 * Initialize a discounted product by reusing the base product constructor.
 * Calculate its sale price from the inherited original price.
 */
public class SuperConstructorProduct {
    // Hold product details shared by specialized products.
    static class Product {
        protected final String name;
        protected final double price;
        // Create a base product with a positive price.
        Product(String name, double price) { if (price < 0) throw new IllegalArgumentException("Price cannot be negative"); this.name = name; this.price = price; }
        // Return the original product price.
        double price() { return price; }
    }
    // Extend a product with a percentage discount.
    static class DiscountProduct extends Product {
        private final double discount;
        // Reuse the base constructor and store a discount rate.
        DiscountProduct(String name, double price, double discount) { super(name, price); if (discount < 0 || discount > 100) throw new IllegalArgumentException("Invalid discount"); this.discount = discount; }
        // Return the price after discount is applied.
        double salePrice() { return price() * (1 - discount / 100.0); }
    }
    // Demonstrate the inherited product value in a discount calculation.
    public static void main(String[] args) { System.out.println(new DiscountProduct("Bag", 80, 15).salePrice()); }
}
