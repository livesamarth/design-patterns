package org.example.vehicle;

public class Swift implements Vehicle {

    private String name = "Swift";
    @Override
    public int average() {
        return 25;
    }

    @Override
    public String getName() {
        return name;
    }
}
