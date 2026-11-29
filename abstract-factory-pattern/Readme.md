## Abstract Factory Design Pattern

### Usage:
- Suppose there are multiple categories of vehicles such as luxury and ordinary vehicles.
- Each category contains a set of different vehicle types, such as `BMW` and `Mercedes` for luxury vehicles and `Hyundai` and `Swift` for ordinary vehicles.
- The calling class should be able to create a vehicle family without directly instantiating concrete vehicle classes.

### Solution:
- The above problem is solved using abstract factory pattern.
- We create a `Vehicle` interface with methods such as `average()` and `getName()`.
- We create a `VehicleFactory` interface to expose the `getVehicle()` method for creating vehicles.
- The `LuxuryVehicleFactory` and `OrdinaryVehicleFactory` classes implement `VehicleFactory` and create vehicles for their respective categories.
- We create another class named `VehicleTypeFactory` that exposes a `getFactory()` method.
- The `getFactory()` method receives the vehicle category and returns the corresponding `VehicleFactory` implementation.
- The calling class first gets a factory and then requests a vehicle from that factory.
- This way related objects are created through a common factory abstraction.
