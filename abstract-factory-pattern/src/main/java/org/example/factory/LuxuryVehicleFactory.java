package org.example.factory;

import org.example.vehicle.BMW;
import org.example.vehicle.Mercedes;
import org.example.vehicle.Vehicle;

public class LuxuryVehicleFactory implements VehicleFactory {
    public Vehicle getVehicle(String input) {
        switch (input) {
            case "MERCEDES":
                return new Mercedes();
            case "BMW":
                return new BMW();
            default:
                return null;
        }
    }
}
