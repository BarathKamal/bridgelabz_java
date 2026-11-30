
package com.bridgelabz.design_patterns.structural_patterns;

/*
 * Program to demonstrate the Proxy design pattern
 * using Image Viewer with RealImage and ProxyImage
 */

// Subject interface
interface Image {
    void display();
}

// Real Subject
class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadImage();
    }

    // Simulates loading an image
    private void loadImage() {
        System.out.println("Loading image: " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}

// Proxy class
class ProxyImage implements Image {
    private String filename;
    private RealImage realImage;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    // Creates RealImage only when required
    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }

        realImage.display();
    }
}

public class ProxyPattern {
    public static void main(String[] args) {

        // Creating proxy objects
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        // Image is loaded only when display() is called
        image1.display();
        image1.display();

        image2.display();
    }
}

