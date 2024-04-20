## Strategy Desing Pattern

### Usage:
- Suppose there is a class as `Vehicle` which has method `drive()`.  
- Now this class is extended by other implementing classes such as `GoodsVehicle`, `OffroadVehicle` and `SportsVehicle`.  
- The respective child classes override the `drive()` method as per their requirements
- The `OffraodVehicle` and `SportsVehicle` has same implementation for `drive()` method, this creates code duplication.

### Solution:
- The above problem is solved using strategy pattern.
- We create another interface named `DriveStrategy` with `drive()` method and have implementations for it. Namely, `NormalDriveStrategy` and `SportsDriveStrategy`
- Now the `Vehicle` class is composed of a `DriveStrategy` reference which is set through dependency injection.
- The `Vehicle` class in its own `drive()` method calls the respective `DriveStrategy` object's `drive()` method.
- This way code duplication is prevented.

