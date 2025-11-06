package SDP_assignment7.concrete;

import SDP_assignment7.observer.MessageObserver;

public class User implements MessageObserver {
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}
