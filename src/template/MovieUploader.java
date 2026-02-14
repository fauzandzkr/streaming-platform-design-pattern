package template;

/**
 * Implementasi spesifik upload untuk konten jenis Film.
 * Bagian dari tugas Anggota 3 (Template Method Pattern).
 */
public class MovieUploader extends ContentUploader {
    
    @Override
    protected void applyCompression() {
        // Implementasi spesifik: Film layar lebar menggunakan kompresi H.265
        System.out.println("[Template] Langkah 2: Mengompresi file Film menggunakan codec H.265 (High Quality).");
    }
}