package org.example.vehicle;

public class BMW implements Vehicle {

    private String name = "BMW";
    @Override
    public int average() {
        return 10;
    }

    public String getName() {
        return name;
    }
}
