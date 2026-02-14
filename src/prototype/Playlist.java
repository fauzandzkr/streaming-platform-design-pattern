package prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Playlist (Prototype Pattern - Anggota 4).
 * Kelas ini mendukung pengkloningan diri sendiri untuk membuat daftar putar baru
 * berdasarkan daftar putar yang sudah ada.
 */
public class Playlist implements Cloneable {
    private String name;
    private List<String> movieTitles;

    public Playlist(String name) {
        this.name = name;
        this.movieTitles = new ArrayList<>();
    }

    /**
     * Menambahkan judul konten ke dalam daftar putar.
     */
    public void addContent(String title) {
        movieTitles.add(title);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Menampilkan isi daftar putar.
     */
    public void showPlaylist() {
        System.out.println("[Prototype] Playlist: " + name);
        System.out.println("[Prototype] Daftar Film: " + movieTitles);
    }

    /**
     * Implementasi metode clone untuk melakukan kloning objek.
     * Menggunakan Deep Copy untuk list agar data aman.
     */
    @Override
    public Playlist clone() {
        try {
            Playlist cloned = (Playlist) super.clone();
            // Melakukan deep copy pada list movieTitles
            cloned.movieTitles = new ArrayList<>(this.movieTitles);
            return cloned;
        } catch (CloneNotSupportedException e) {
            System.err.println("Gagal mengkloning Playlist.");
            return null;
        }
    }
}