package com.bridgelabz.java_classes_and_objects.level_1;

/**
 * Represent a product line with a unit price and quantity.
 * Calculate the line total and reject invalid product values.
 */
public class ShoppingCartLine {
    private final String product; private final double unitPrice; private int quantity;

    // Initialize this object's validated fields.
    public ShoppingCartLine(String product, double unitPrice, int quantity) { if (product == null || product.isBlank() || unitPrice < 0 || quantity < 0) throw new IllegalArgumentException("Invalid cart line"); this.product = product; this.unitPrice = unitPrice; this.quantity = quantity; }

    // Calculate the extended price for the stored quantity.
    public double lineTotal() { return unitPrice * quantity; }
    // Increase the cart-line quantity by a positive amount.
    public void addQuantity(int amount) { if (amount <= 0) throw new IllegalArgumentException("Quantity must be positive"); quantity += amount; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { ShoppingCartLine line = new ShoppingCartLine("Notebook", 3.5, 2); line.addQuantity(1); System.out.println(line.lineTotal()); }
}
