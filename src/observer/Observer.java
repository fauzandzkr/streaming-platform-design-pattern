package observer;

/**
 * Interface dasar untuk para pengamat (Subscriber).
 * Bagian dari Observer Pattern (Anggota 2)
 */
public interface Observer {
    void update(String message);
}