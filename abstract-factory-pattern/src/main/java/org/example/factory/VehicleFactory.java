package org.example.factory;

import org.example.vehicle.Vehicle;

public interface VehicleFactory {
    Vehicle getVehicle(String input);
}
