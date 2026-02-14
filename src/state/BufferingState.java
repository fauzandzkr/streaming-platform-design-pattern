package state;

/**
 * Status saat video sedang memuat data (Buffering).
 */
public class BufferingState implements PlayerState {
    @Override
    public void action() {
        System.out.println("[State] Player: Sedang memuat data (Buffering)...");
    }
    @Override
    public void pressPlay() {
        System.out.println("[State] Player: Sedang memuat data (Buffering)... Harap tunggu sebentar.");
    }

    @Override
    public String getStatusName() {
        return "BUFFERING";
    }
}