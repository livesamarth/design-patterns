package org.example.vehicle;

public class Mercedes implements Vehicle {

    private String name = "Mercedes";
    @Override
    public int average() {
        return 8;
    }

    @Override
    public String getName() {
        return name;
    }
}
