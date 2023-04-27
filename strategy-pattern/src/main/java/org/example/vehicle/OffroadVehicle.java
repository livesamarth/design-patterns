package org.example.vehicle;

import org.example.strategy.SportsDriveStrategy;

public class OffroadVehicle extends Vehicle {

    public OffroadVehicle() {
        super(new SportsDriveStrategy());
    }
}