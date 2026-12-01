package com.bridgelabz.java_constructors.level_2;

/**
 * Construct an invoice from line items and a tax rate.
 * Calculate the final amount from all supplied line values.
 */
public class InvoiceRecord {
    private final String invoiceNumber; private final java.util.List<Double> lineItems; private final double taxRate;

    // Initialize this object's validated fields.
    public InvoiceRecord(String invoiceNumber, java.util.List<Double> lineItems, double taxRate) { if (invoiceNumber == null || invoiceNumber.isBlank() || taxRate < 0) throw new IllegalArgumentException("Invalid invoice"); this.invoiceNumber = invoiceNumber; this.lineItems = new java.util.ArrayList<>(lineItems); this.taxRate = taxRate; }

    // Calculate the fare from distance and surcharge.
    public double total() { double subtotal = lineItems.stream().mapToDouble(Double::doubleValue).sum(); return subtotal * (1 + taxRate / 100.0); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new InvoiceRecord("INV-7", java.util.List.of(20.0, 30.0), 18).total()); }
}
