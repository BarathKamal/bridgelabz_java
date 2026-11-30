package com.bridgelabz.design_patterns.behavioral_patterns;

/*
 * Program to demonstrate the Template Method design pattern
 * using Tea and Coffee preparation
 */

// Abstract class - Beverage
abstract class Beverage {

    // Template method defining the preparation steps
    public final void prepareBeverage() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Common method
    public void boilWater() {
        System.out.println("Boiling water...");
    }

    // Steps implemented by subclasses
    abstract void brew();

    // Common method
    public void pourInCup() {
        System.out.println("Pouring into cup...");
    }

    // Steps implemented by subclasses
    abstract void addCondiments();
}

// Concrete Class 1 - Tea
class Tea extends Beverage {

    @Override
    public void brew() {
        System.out.println("Steeping tea leaves...");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding lemon...");
    }
}

// Concrete Class 2 - Coffee
class Coffee extends Beverage {

    @Override
    public void brew() {
        System.out.println("Brewing coffee powder...");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding milk and sugar...");
    }
}

public class TemplateMethodPattern {
    public static void main(String[] args) {

        // Preparing Tea
        Beverage tea = new Tea();
        System.out.println("Preparing Tea:");
        tea.prepareBeverage();

        System.out.println();

        // Preparing Coffee
        Beverage coffee = new Coffee();
        System.out.println("Preparing Coffee:");
        coffee.prepareBeverage();
    }
}
