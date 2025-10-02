package org.example;

public class MainApp {
    public static void main(String[] args) {
        User user = new User("Tanuja");

        user.subscribe(new Channel("Sports", 100));
        user.subscribe(new Channel("Movies", 150));
        user.subscribe(new Channel("News", 50));

        // 🔴 Currently: No billing system implemented
        // TODO: Implement billing system
        //Implement a billing system that calculates the total cost of subscribed channels. The bill should also show username, list of channels, and total price
    }
}
