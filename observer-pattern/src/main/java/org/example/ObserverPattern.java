package org.example;

import org.example.observable.IphoneStockObservable;
import org.example.observable.StockObservable;
import org.example.observer.EmailAlertObserver;
import org.example.observer.NotificationAlertObserver;
import org.example.observer.PhoneAlertObserver;

public class ObserverPattern {
    public static void main(String[] args) {

        StockObservable iphoneStockObservable = new IphoneStockObservable();

        NotificationAlertObserver observer1 = new EmailAlertObserver(iphoneStockObservable);
        NotificationAlertObserver observer2 = new PhoneAlertObserver(iphoneStockObservable);

        iphoneStockObservable.add(observer1);
        iphoneStockObservable.add(observer2);

        iphoneStockObservable.setStockCount(10);
        iphoneStockObservable.setStockCount(0);
        iphoneStockObservable.setStockCount(20);
    }
}