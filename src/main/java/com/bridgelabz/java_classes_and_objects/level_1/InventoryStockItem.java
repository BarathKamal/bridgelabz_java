package com.bridgelabz.java_classes_and_objects.level_1;

/**
 * Model stock for one product in a warehouse.
 * Prevent restocking or reservations from creating invalid quantities.
 */
public class InventoryStockItem {
    private final String sku; private int quantity;

    // Initialize this object's validated fields.
    public InventoryStockItem(String sku, int quantity) { if (sku == null || sku.isBlank() || quantity < 0) throw new IllegalArgumentException("Invalid stock item"); this.sku = sku; this.quantity = quantity; }

    // Increase the product quantity by a positive amount.
    public void restock(int amount) { if (amount <= 0) throw new IllegalArgumentException("Restock amount must be positive"); quantity += amount; }
    // Remove stock only when the requested amount is available.
    public boolean reserve(int amount) { if (amount <= 0 || amount > quantity) return false; quantity -= amount; return true; }
    // Return the current available stock quantity.
    public int quantityOnHand() { return quantity; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { InventoryStockItem item = new InventoryStockItem("PEN-1", 12); item.reserve(5); System.out.println(item.quantityOnHand()); }
}
