package com.practice;

public interface NotificationStrategy {
    void notifyUser(double price);
}
class EmailNotification implements NotificationStrategy {
    public void notifyUser(double price) {
        System.out.println("Email: com.practice.Stock price updated to " + price);
    }
}

class SMSNotification implements NotificationStrategy {
    public void notifyUser(double price) {
        System.out.println("SMS: com.practice.Stock price updated to " + price);
    }
}

class PushNotification implements NotificationStrategy {
    public void notifyUser(double price) {
        System.out.println("Push: com.practice.Stock price updated to " + price);
    }
}

class User implements Observer {
    private String name;
    private NotificationStrategy strategy;

    public User(String name, NotificationStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
    }

    public void update(double price) {
        System.out.print(name + " -> ");
        strategy.notifyUser(price);
    }
}

