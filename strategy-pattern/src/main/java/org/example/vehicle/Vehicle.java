package org.example.vehicle;

import org.example.strategy.DriveStrategy;

public class Vehicle {
    private DriveStrategy strategy;

    Vehicle() {}
    Vehicle(DriveStrategy strategy) {
        this.strategy = strategy;
    }

    public void drive() {
        this.strategy.drive();
    }
}
