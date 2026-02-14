package adapter;

import factory.Content;

/**
 * AVIAdapter (Adapter Pattern - Anggota 4).
 * Kelas ini berfungsi sebagai jembatan agar OldMediaEngine (Legacy)
 * dapat digunakan oleh sistem baru melalui interface Content.
 */
public class AVIAdapter implements Content {
    
    private OldMediaEngine legacyEngine;
    private String filename;

    /**
     * Konstruktor untuk menginisialisasi adapter dengan file tertentu.
     * @param filename Nama file video format lama (.avi)
     */
    public AVIAdapter(String filename) {
        this.legacyEngine = new OldMediaEngine();
        this.filename = filename;
    }

    /**
     * Implementasi metode play() dari interface Content.
     * Secara internal, metode ini mengalihkan tugas ke mesin lama.
     */
    @Override
    public void play() {
        System.out.println("[Adapter] Mendeteksi format lama. Menggunakan jembatan adapter...");
        // Memanggil fungsi spesifik dari legacy engine
        legacyEngine.playOldAVI(filename);
    }
}