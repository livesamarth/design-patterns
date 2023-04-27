package org.example.observable;

import org.example.observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneStockObservable implements StockObservable {

    private List<NotificationAlertObserver> observers = new ArrayList<>();
    private int stockCount = 0;

    public void add(NotificationAlertObserver nao) {
        observers.add(nao);
    }

    public void remove(NotificationAlertObserver nao) {
        observers.remove(nao);
    }

    public void notifySubscribers() {
        for(NotificationAlertObserver observer : observers) {
            observer.update();
        }
    }

    public void setStockCount(int newStockCount) {
        if(this.stockCount == 0 && newStockCount != 0) {
            this.stockCount = newStockCount;
            notifySubscribers();
        } else {
            this.stockCount = newStockCount;
        }
    }

    public int getStockCount() {
        return stockCount;
    }
}
