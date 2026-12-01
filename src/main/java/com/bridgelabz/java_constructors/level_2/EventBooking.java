package com.bridgelabz.java_constructors.level_2;

/**
 * Create an event booking and calculate its price.
 * Apply a group discount only when the attendee count reaches a threshold.
 */
public class EventBooking {
    private final String eventName; private final int attendees; private final double ticketPrice;

    // Initialize this object's validated fields.
    public EventBooking(String eventName, int attendees, double ticketPrice) { if (attendees <= 0 || ticketPrice < 0) throw new IllegalArgumentException("Invalid booking"); this.eventName = eventName; this.attendees = attendees; this.ticketPrice = ticketPrice; }

    // Calculate the ticket total after any group discount.
    public double totalPrice(double discountPercent, int groupThreshold) { double discount = attendees >= groupThreshold ? discountPercent : 0; return attendees * ticketPrice * (1 - discount / 100.0); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new EventBooking("Java Day", 12, 40).totalPrice(10, 10)); }
}
