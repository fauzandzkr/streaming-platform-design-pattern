package adapter;

/**
 * Kelas Legacy (Lama) yang hanya mengerti cara memutar format AVI.
 * Ini adalah 'Adaptee' yang akan dihubungkan ke sistem baru.
 */
public class OldMediaEngine {
    
    /**
     * Metode spesifik pada mesin lama.
     */
    public void playOldAVI(String filename) {
        System.out.println("[Adapter] Memulai mesin pemutar lama...");
        System.out.println("[Adapter] Mengonversi stream AVI: " + filename);
        System.out.println("[Adapter] Video format lama berhasil diputar.");
    }
}