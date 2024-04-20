## Observer Design Pattern

### Usage:
- Suppose there are `NotificationAlert` classes such as `EmailAlert` etc. and stock classes such as `IphoneStock`.  
- The role of these alerts classes is to send alert upon stock change in an inventory.
- How will alert classes get to know if the stock has been changed?

### Solution:
- The idea is to use observer pattern to solve the issue.
- There are two parties involved, mainly an observer and an observable.
- In this case, `EmailAlert` is an observer and `IphoneStock` is an observable.
- The observable class `IphoneStockObservable` maintains a list of `NotificationAlertObserver` and exposes method such as `add()`, `remove()` to add or remove `NotificationAlertObserver` objects.
- The observable class also exposes method such as `setStockCount()`/`getStockCount()` to update or fetch stock data.
- The observer class `EmailAlertObserver` exposes method such as `update()` which gets called by the observable class.
- Once the `setStockCount()` method is invoked on the observable class, it internally calls `update()` method of all observers that it has.
- This way the observer classes get to know that the stock has been updated and it calls `alert()` to notify through given means of communication.