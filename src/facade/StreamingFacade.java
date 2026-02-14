package facade;

import builder.UserProfile;

/**
 * Facade yang telah diperbarui untuk mengintegrasikan 
 * fungsionalitas UserProfile (Builder) dan ContentService (Proxy).
 */
public class StreamingFacade {
    private AuthService authService;
    private ContentService contentService;

    public StreamingFacade() {
        this.authService = new AuthService();
        this.contentService = new ContentService();
    }

    /**
     * Menonton konten dengan verifikasi profil lengkap.
     * @param user Objek profil dari Builder Pattern
     * @param title Judul film
     * @param isPremium Status langganan saat ini
     */
    public void watchContent(UserProfile user, String title, boolean isPremium) {
        System.out.println("\n--- MEMULAI SESI: " + title + " UNTUK " + user.getUsername() + " ---");
        
        // 1. Proses Login (Raffi)
        if (authService.login(user.getUsername())) {
            
            // 2. Cek Subscription (Raffi)
            authService.checkSubscription(isPremium);
            
            // 3. Jalankan Konten (Integrasi Factory, Decorator, Proxy, Observer)
            // Di sini pengecekan umur oleh Proxy Anggota 3 terjadi
            contentService.playContent(user, title);
            
        } else {
            System.out.println("[Auth] Login gagal. Silakan cek kembali username Anda.");
        }
    }
}