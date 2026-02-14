import singleton.StreamingConfig;
import strategy.*;
import builder.UserProfile;
import builder.UserProfileBuilder;
import template.ContentUploader;
import template.MovieUploader;
import facade.StreamingFacade;
import factory.Content;
import adapter.AVIAdapter;
import prototype.Playlist;
import state.VideoPlayer;
import state.PlayingState;

/**
 * Main.java - Entry Point dengan Output yang Dipercantik
 * Menguji seluruh 12 Design Patterns dalam satu alur kerja logis.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        printHeader("SISTEM PLATFORM STREAMING TERPADU");

        // --- PHASE 1: KONFIGURASI & USER (Singleton & Builder) ---
        printSection("1. PENGATURAN GLOBAL & PROFIL");
        StreamingConfig config = StreamingConfig.getInstance();
        System.out.println(" ⚙️  Konfigurasi [" + config.getRegion() + "] | Kualitas: " + config.getDefaultQuality());

        UserProfile user1 = new UserProfileBuilder()
                .setUsername("Raffi_Ariantara")
                .setAge(21)
                .setPremium(true)
                .build();
        
        UserProfile user2 = new UserProfileBuilder()
                .setUsername("Bocil_Gaming")
                .setAge(12)
                .build();

        System.out.println(" 👤 User 1: " + user1);
        System.out.println(" 👤 User 2: " + user2);


        // --- PHASE 2: ALUR UTAMA (Facade, Factory, Decorator, Proxy, Observer) ---
        printSection("2. SIMULASI PEMUTARAN KONTEN");
        StreamingFacade facade = new StreamingFacade();
        
        System.out.println("\n▶️ [SKENARIO A: Akses Konten Dewasa]");
        facade.watchContent(user1, "The Godfather (18+)", user1.isPremium());

        System.out.println("\n▶️ [SKENARIO B: Batasan Umur]");
        facade.watchContent(user2, "Deadpool (18+)", user2.isPremium());


        // --- PHASE 3: TRANSAKSI (Strategy) ---
        printSection("3. SISTEM PEMBAYARAN");
        Subscription sub = new Subscription();
        sub.setPaymentStrategy(new EWalletPayment());
        sub.processPayment(50000);


        // --- PHASE 4: STATUS PEMUTAR (State) ---
        printSection("4. STATUS VIDEO PLAYER");
        VideoPlayer player = new VideoPlayer();
        player.requestPlay(); // Masih buffering
        player.setState(new PlayingState());
        player.requestPlay(); // Sekarang playing


        // --- PHASE 5: KOMPATIBILITAS (Adapter) ---
        printSection("5. PENANGANAN FORMAT LAMA");
        Content legacy = new AVIAdapter("Dokumentasi_Keluarga_1996.avi");
        legacy.play();


        // --- PHASE 6: FITUR PLAYLIST (Prototype) ---
        printSection("6. PENGELOLAAN DAFTAR PUTAR");
        Playlist original = new Playlist("Favorit Pekan Ini");
        original.addContent("Inception");
        original.showPlaylist();

        Playlist cloned = original.clone();
        if (cloned != null) {
            cloned.setName("Salinan Daftar Nonton");
            cloned.addContent("Interstellar");
            cloned.showPlaylist();
        }


        // --- PHASE 7: SISTEM ADMIN (Template Method) ---
        printSection("7. STUDIO DASHBOARD (UPLOAD)");
        ContentUploader uploader = new MovieUploader();
        uploader.uploadProcess();

        printFooter();
    }

    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" " + title);
        System.out.println("=".repeat(60));
    }

    private static void printSection(String section) {
        System.out.println("\n" + "-".repeat(10) + " " + section + " " + "-".repeat(10));
    }

    private static void printFooter() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("         ✅ SELURUH 12 DESIGN PATTERN BERHASIL DIUJI");
        System.out.println("=".repeat(60) + "\n");
    }
}