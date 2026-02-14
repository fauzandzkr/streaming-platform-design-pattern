package builder;

/**
 * Kelas UserProfile merepresentasikan data pengguna.
 * Objek ini dibangun menggunakan UserProfileBuilder.
 */
public class UserProfile {
    private String username;
    private int age;
    private boolean isPremium;

    // Konstruktor protected agar hanya bisa dipanggil oleh Builder
    protected UserProfile(String username, int age, boolean isPremium) {
        this.username = username;
        this.age = age;
        this.isPremium = isPremium;
    }

    // Getter
    public String getUsername() { return username; }
    public int getAge() { return age; }
    public boolean isPremium() { return isPremium; }

    @Override
    public String toString() {
        return "Profile [User: " + username + ", Age: " + age + ", Premium: " + isPremium + "]";
    }
}