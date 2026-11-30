package com.bridgelabz.design_patterns.behavioral_patterns;

/*
 * Program to demonstrate the Strategy design pattern
 * using different payment methods
 */

// Strategy interface
interface PaymentStrategy {
    void pay(double amount);
}

// Concrete Strategy 1 - CreditCardPayment
class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card");
    }
}

// Concrete Strategy 2 - UpiPayment
class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

// Concrete Strategy 3 - CashPayment
class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Cash");
    }
}

// Context class
class PaymentContext {
    private PaymentStrategy paymentStrategy;

    // Setting the payment strategy
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Delegating payment to selected strategy
    public void makePayment(double amount) {
        paymentStrategy.pay(amount);
    }
}

public class StrategyPattern {
    public static void main(String[] args) {

        PaymentContext payment = new PaymentContext();

        // Selecting Credit Card payment
        payment.setPaymentStrategy(new CreditCardPayment());
        payment.makePayment(1000);

        // Selecting UPI payment
        payment.setPaymentStrategy(new UpiPayment());
        payment.makePayment(500);

        // Selecting Cash payment
        payment.setPaymentStrategy(new CashPayment());
        payment.makePayment(200);
    }
}
