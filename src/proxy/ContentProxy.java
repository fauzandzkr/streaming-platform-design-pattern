package proxy;

import factory.Content;
import builder.UserProfile;

/**
 * Proxy Pattern untuk proteksi konten berdasarkan umur.
 * Bertindak sebagai perantara sebelum memutar konten asli.
 * Bagian dari tugas Anggota 3.
 */
public class ContentProxy implements Content {
    private Content realContent;
    private UserProfile user;

    /**
     * Konstruktor Proxy.
     * @param realContent Objek konten asli yang akan diputar jika verifikasi lolos.
     * @param user Objek profil pengguna hasil dari Builder Pattern.
     */
    public ContentProxy(Content realContent, UserProfile user) {
        this.realContent = realContent;
        this.user = user;
    }

    @Override
    public void play() {
        // Logika pengecekan umur (Gatekeeping)
        System.out.println("[Proxy] Melakukan verifikasi keamanan untuk user: " + user.getUsername());
        
        if (user.getAge() < 17) {
            System.out.println("[Proxy] Akses Ditolak! Pengguna belum cukup umur (17+) untuk menonton konten ini.");
        } else {
            System.out.println("[Proxy] Verifikasi Berhasil. Memanggil konten asli...");
            // Delegasi ke objek asli
            realContent.play();
        }
    }
}