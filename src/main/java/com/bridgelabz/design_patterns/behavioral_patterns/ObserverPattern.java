package com.bridgelabz.design_patterns.behavioral_patterns;

import java.util.List;
import java.util.ArrayList;

/*
 * Program to demonstrate the Observer design pattern
 * using Weather Station and Weather Displays
 */

// Observer interface
interface Observer {
    void update(float temperature);
}

// Subject interface
interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}

// Concrete Subject - WeatherStation
class WeatherStation implements Subject {
    private List<Observer> observers;
    private float temperature;

    public WeatherStation() {
        observers = new ArrayList<>();
    }

    // Registering an observer
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    // Removing an observer
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // Notifying all registered observers
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature);
        }
    }

    // Updating temperature and notifying observers
    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers();
    }
}

// Concrete Observer 1 - MobileDisplay
class MobileDisplay implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("Mobile Display: Temperature is " + temperature + "°C");
    }
}

// Concrete Observer 2 - TelevisionDisplay
class TelevisionDisplay implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("TV Display: Temperature is " + temperature + "°C");
    }
}

public class ObserverPattern {
    public static void main(String[] args) {

        WeatherStation station = new WeatherStation();

        // Creating observer objects
        Observer mobile = new MobileDisplay();
        Observer television = new TelevisionDisplay();

        // Registering observers
        station.addObserver(mobile);
        station.addObserver(television);

        // Updating temperature and notifying observers
        station.setTemperature(30.5f);
        station.setTemperature(32.0f);

        // Removing an observer
        station.removeObserver(mobile);

        // Only remaining observers receive updates
        station.setTemperature(35.0f);
    }
}
