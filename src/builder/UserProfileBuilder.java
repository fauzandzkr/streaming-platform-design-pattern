package builder;

/**
 * Builder Pattern untuk memudahkan pembuatan objek UserProfile.
 * Bagian dari tugas Anggota 3.
 */
public class UserProfileBuilder {
    private String username;
    private int age;
    private boolean isPremium = false;

    public UserProfileBuilder setUsername(String username) {
        this.username = username;
        return this;
    }

    public UserProfileBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    public UserProfileBuilder setPremium(boolean isPremium) {
        this.isPremium = isPremium;
        return this;
    }

    /**
     * Merakit semua atribut menjadi satu objek UserProfile.
     */
    public UserProfile build() {
        return new UserProfile(username, age, isPremium);
    }
}