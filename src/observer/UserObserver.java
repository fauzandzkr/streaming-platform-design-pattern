package observer;

/**
 * Implementasi nyata dari Observer untuk pengguna (User).
 */
public class UserObserver implements Observer {
    private String name;

    public UserObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("[Observer] Notifikasi untuk " + name + ": " + message);
    }
}