package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Kelas Subject yang mengelola daftar observer dan mengirimkan notifikasi.
 */
public class NotificationService {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyAllObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}