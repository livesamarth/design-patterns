package org.example;

import org.example.base.VegDelight;
import org.example.decorator.CheeseTopping;
import org.example.decorator.MushroomTopping;

public class DecoratorPattern {
    public static void main(String[] args) {

        System.out.println("Price for VegDelight + Cheese + Mushroom: " + new MushroomTopping(new CheeseTopping(new VegDelight())).cost());
    }
}