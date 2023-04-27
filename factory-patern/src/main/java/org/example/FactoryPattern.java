package org.example;

import org.example.factory.ShapeFactory;
import org.example.shape.Shape;

public class FactoryPattern {
    public static void main(String[] args) {
        Shape shape1 = ShapeFactory.getShape("CIRCLE");
        Shape shape2 = ShapeFactory.getShape("RECTANGLE");

        shape1.draw();
        shape2.draw();

    }
}