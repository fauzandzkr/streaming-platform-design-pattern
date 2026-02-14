package state;

/**
 * Context class yang menyimpan status pemutar video saat ini.
 * Memungkinkan transisi antar status.
 */
public class VideoPlayer {
    private PlayerState currentState;

    public VideoPlayer() {
        // Status awal ketika player baru dibuka adalah Buffering
        this.currentState = new BufferingState();
    }

    /**
     * Mengubah status player (misal dari Buffering ke Playing).
     * @param state Status baru.
     */
    public void setState(PlayerState state) {
        this.currentState = state;
        System.out.println("[State] Transisi: Player sekarang berada dalam status " + state.getStatusName());
    }

    /**
     * Menjalankan aksi berdasarkan status saat ini.
     */
    public void requestPlay() {
        currentState.pressPlay();
    }
    
    public PlayerState getCurrentState() {
        return currentState;
    }
}