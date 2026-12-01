package com.bridgelabz.java_constructors.level_1;

/**
 * Create rectangles with default, square, or width-and-height dimensions.
 * Validate dimensions in the most specific constructor.
 */
public class RectangleWithOverloads {
    private final double width; private final double height;

    // Create a rectangle with explicit width and height.
    public RectangleWithOverloads(double width, double height) { if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive"); this.width = width; this.height = height; }
    // Create a square using one side length.
    public RectangleWithOverloads(double side) { this(side, side); }
    // Create a default rectangle with sides one and one.
    public RectangleWithOverloads() { this(1, 1); }

    // Calculate the rectangle area from its dimensions.
    public double area() { return width * height; }
    // Calculate the total length around the rectangle.
    public double perimeter() { return 2 * (width + height); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new RectangleWithOverloads(4).area()); }
}
