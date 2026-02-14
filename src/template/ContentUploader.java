package template;

/**
 * Template Method Pattern untuk proses upload konten.
 * Mendefinisikan kerangka kerja algoritma upload yang baku.
 * Bagian dari tugas Anggota 3.
 */
public abstract class ContentUploader {

    /**
     * Template Method yang mendefinisikan urutan langkah upload.
     * Dibuat final agar urutannya tidak bisa diubah oleh subclass.
     */
    public final void uploadProcess() {
        validateFile();
        applyCompression(); // Langkah ini akan bervariasi tergantung jenis konten
        saveToDatabase();
        System.out.println("[Template] Selesai: Konten siap dipublikasikan.\n");
    }

    private void validateFile() {
        System.out.println("[Template] Langkah 1: Memvalidasi integritas file video...");
    }

    /**
     * Primitive operation: Langkah yang wajib diimplementasikan oleh subclass.
     */
    protected abstract void applyCompression();

    private void saveToDatabase() {
        System.out.println("[Template] Langkah 3: Menyimpan metadata dan file ke database server.");
    }
}