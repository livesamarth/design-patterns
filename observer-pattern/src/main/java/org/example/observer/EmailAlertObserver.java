package org.example.observer;

import org.example.observable.StockObservable;

public class EmailAlertObserver implements NotificationAlertObserver {

    private StockObservable stockObservable;

    public EmailAlertObserver(StockObservable stockObservable) {
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        int updatedStockCount = this.stockObservable.getStockCount();
        notify(updatedStockCount);
    }

    public void notify(int updatedStockCount) {
        System.out.println("Email Alert: Product is in stock, hurry up!! StockCount: " + updatedStockCount);
    }
}
