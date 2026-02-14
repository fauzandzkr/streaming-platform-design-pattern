package facade;

/**
 * AuthService sederhana untuk menangani proses login dan pengecekan langganan.
 * Digunakan oleh StreamingFacade untuk memvalidasi akses awal.
 */
public class AuthService {

    /**
     * Simulasi proses login berdasarkan username.
     * @param username Nama pengguna dari objek UserProfile
     * @return true jika login berhasil
     */
    public boolean login(String username) {
        if (username != null && !username.isEmpty()) {
            System.out.println("[Auth] User '" + username + "' berhasil login.");
            return true;
        }
        System.out.println("[Auth] Login gagal: Username kosong.");
        return false;
    }

    /**
     * Simulasi pengecekan status langganan.
     * Membantu menentukan apakah dekorasi tambahan (seperti 4K) bisa diberikan.
     * @param isPremium status premium user
     */
    public void checkSubscription(boolean isPremium) {
        if (isPremium) {
            System.out.println("[Auth] Status user: PREMIUM (Akses Fitur Eksklusif Terbuka).");
        } else {
            System.out.println("[Auth] Status user: REGULAR.");
        }
    }
}