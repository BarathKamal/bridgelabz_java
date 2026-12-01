package com.bridgelabz.java_oop_core;

/**
 * Coordinate lights and a thermostat in a simple home routine.
 * Return the resulting device settings for a named scene.
 */
public class SmartHomeRoutine {
    private boolean lightsOn;
    private int temperature = 20;
    // Apply the requested scene to home devices.
    public void activate(String scene) { switch (scene) { case "away" -> { lightsOn = false; temperature = 17; } case "evening" -> { lightsOn = true; temperature = 21; } case "night" -> { lightsOn = false; temperature = 19; } default -> throw new IllegalArgumentException("Unknown scene"); } }
    // Describe the current smart-home device settings.
    public String status() { return "lights=" + lightsOn + ", temperature=" + temperature; }
    // Demonstrate activating a preset home routine.
    public static void main(String[] args) { SmartHomeRoutine home = new SmartHomeRoutine(); home.activate("evening"); System.out.println(home.status()); }
}
