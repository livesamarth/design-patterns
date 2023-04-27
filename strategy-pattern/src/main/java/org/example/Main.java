package org.example;

import org.example.vehicle.GoodsVehicle;
import org.example.vehicle.SportsVehicle;
import org.example.vehicle.Vehicle;

class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new SportsVehicle();
        vehicle.drive();
    }
}