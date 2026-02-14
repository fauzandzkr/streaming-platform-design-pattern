package state;

/**
 * Status saat video sedang berjalan (Playing).
 * Implementasi konkret dari interface PlayerState.
 */
public class PlayingState implements PlayerState {
    
    @Override
    public void action() {
        System.out.println("[State] Player: Berjalan (Playing).");
    }

    @Override
    public void pressPlay() {
        System.out.println("[State] Player: Video sudah diputar. Menekan play akan menjeda video (Pause).");
    }

    @Override
    public String getStatusName() {
        return "PLAYING";
    }
}