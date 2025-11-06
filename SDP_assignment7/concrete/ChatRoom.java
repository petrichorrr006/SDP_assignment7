package SDP_assignment7.concrete;

import SDP_assignment7.observer.MessageObserver;
import SDP_assignment7.observer.MessageSubject;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements MessageSubject {
    private List<MessageObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(MessageObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(MessageObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (MessageObserver observer : observers) {
            observer.update(message);
        }
    }

    public void sendMessage(String message) {
        System.out.println("ChatRoom: New message -> " + message);
        notifyObservers(message);
    }
}
