package org.example.factory;

import org.example.shape.Circle;
import org.example.shape.Rectangle;
import org.example.shape.Shape;

public class ShapeFactory {
    private Shape shape;

    public static Shape getShape(String input) {
        switch (input) {
            case "RECTANGLE":
                return new Rectangle();
            case "CIRCLE":
                return new Circle();
            default:
                return null;
        }
    }
}
