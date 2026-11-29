## Factory Design Pattern

### Usage:
- Suppose there is a class that needs to create different types of shapes such as `Circle` and `Rectangle`.
- The calling class should not need to know how these shape objects are created.
- If object creation logic is written directly in the calling class, it becomes difficult to maintain as more shapes are added.

### Solution:
- The above problem is solved using factory pattern.
- We create a `Shape` interface and implementations of it named `Circle` and `Rectangle`.
- We create another class named `ShapeFactory` that exposes a `getShape()` method.
- The `getShape()` method receives the shape type and internally creates and returns the corresponding `Shape` object.
- The calling class only works with the `Shape` reference and calls the `draw()` method.
- This way object creation is centralized and the calling class is not dependent on concrete shape classes.
