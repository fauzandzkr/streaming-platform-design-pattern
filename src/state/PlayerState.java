package state;

/**
 * Interface dasar untuk mendefinisikan perilaku berdasarkan status pemutar.
 * Bagian dari State Pattern (Anggota 4).
 */
public interface PlayerState {
    
    /**
     * Menjalankan aksi utama dari status tersebut.
     * Metode ini harus diimplementasikan oleh BufferingState dan PlayingState.
     */
    void action();

    /**
     * Menangani logika saat tombol play ditekan pada status tertentu.
     */
    void pressPlay();
    
    /**
     * Mengembalikan nama status dalam bentuk String untuk keperluan logging/UI.
     */
    String getStatusName();
}