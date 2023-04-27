package org.example.factory;

public class VehicleTypeFactory {

    private VehicleTypeFactory() {}
    public static VehicleFactory getFactory(String input) {
        switch (input) {
            case "LUXURY":
                return new LuxuryVehicleFactory();
            case "ORDINARY":
                return new OrdinaryVehicleFactory();
            default:
                return null;
        }
    }
}
