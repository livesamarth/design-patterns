package org.example.observer;

import org.example.observable.StockObservable;

public class PhoneAlertObserver implements NotificationAlertObserver {

    private StockObservable observable;

    public PhoneAlertObserver(StockObservable observable) {
        this.observable = observable;
    }

    @Override
    public void update() {
        int updatedStockCount = observable.getStockCount();
        notify(updatedStockCount);
    }

    public void notify(int updatedStockCount) {
        System.out.println("Mobile Alert: Product is in stock, hurry up! StockCount: " + updatedStockCount);
    }
}
