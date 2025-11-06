package SDP_assignment7.observer;

public interface MessageSubject {
    void addObserver(MessageObserver observer);
    void removeObserver(MessageObserver observer);
    void notifyObservers(String message);
}
