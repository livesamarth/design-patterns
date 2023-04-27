package org.example.observable;

import org.example.observer.NotificationAlertObserver;

public interface StockObservable {
    void add(NotificationAlertObserver nao);

    void remove(NotificationAlertObserver nao);

    void notifySubscribers();

    void setStockCount(int newStockCount);

    int getStockCount();
}
