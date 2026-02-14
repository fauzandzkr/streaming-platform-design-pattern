package factory;

/**
 * Kelas Factory untuk menentukan objek mana yang harus dibuat
 */
public class ContentFactory {
    
    /**
     * Metode untuk membuat konten berdasarkan tipe
     * @param type "movie" atau "series"
     * @param title Judul konten
     * @return Objek yang mengimplementasikan interface Content
     */
    public Content createContent(String type, String title) {
        if (type.equalsIgnoreCase("movie")) {
            return new Movie(title);
        } else if (type.equalsIgnoreCase("series")) {
            return new TVSeries(title);
        }
        return null;
    }
}