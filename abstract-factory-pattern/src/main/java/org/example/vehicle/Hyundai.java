package org.example.vehicle;

public class Hyundai implements Vehicle {

    private String name = "Hyundai";
    @Override
    public int average() {
        return 18;
    }

    @Override
    public String getName() {
        return name;
    }
}
