package org.example;

import org.example.factory.VehicleTypeFactory;
import org.example.vehicle.Vehicle;

public class AbstractFactoryPattern {
    public static void main(String[] args) {
        Vehicle bmw = VehicleTypeFactory.getFactory("LUXURY").getVehicle("BMW");
        System.out.println(bmw.getName() + " has an average of " + bmw.average());
    }
}