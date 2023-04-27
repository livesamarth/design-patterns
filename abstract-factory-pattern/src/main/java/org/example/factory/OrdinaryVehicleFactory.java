package org.example.factory;

import org.example.vehicle.Hyundai;
import org.example.vehicle.Swift;
import org.example.vehicle.Vehicle;

public class OrdinaryVehicleFactory implements VehicleFactory{
    public Vehicle getVehicle(String input) {
        switch (input) {
            case "HYUNDAI":
                return new Hyundai();
            case "SWIFT":
                return new Swift();
            default:
                return null;
        }
    }
}
