## Decorator Design Pattern

### Usage:
- Suppose there is a base pizza and additional toppings need to be added dynamically.
- The price of a pizza can change based on toppings such as cheese or mushroom.
- Creating a separate class for every possible pizza and topping combination would lead to a large number of classes.

### Solution:
- The above problem is solved using decorator pattern.
- We create a `BasePizza` interface with a `cost()` method.
- The `VegDelight` class implements `BasePizza` and defines the base price of the pizza.
- We create a `ToppingDecorator` interface that also implements `BasePizza`.
- The `CheeseTopping` and `MushroomTopping` classes implement `ToppingDecorator` and contain a reference to another `BasePizza`.
- These decorator classes call the wrapped object's `cost()` method and add their own topping cost.
- Decorators can be nested, so toppings can be combined without creating classes for each combination.
