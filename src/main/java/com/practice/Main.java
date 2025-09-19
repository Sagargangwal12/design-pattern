package com.practice;

public class Main {
    public static void main(String[] args) {
        Stock stock = new Stock();

        User u1 = new User("Sagar", new EmailNotification());
        User u2 = new User("Akash", new SMSNotification());
        User u3 = new User("Dharati", new PushNotification());

        stock.addObserver(u1);
        stock.addObserver(u2);
        stock.addObserver(u3);

        // Price changes
        stock.setPrice(100.50);
        stock.setPrice(105.75);
    }
}
