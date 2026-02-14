package factory;

/**
 * Implementasi nyata untuk konten berupa Film
 */
public class Movie implements Content {
    private String title;

    public Movie(String title) {
        this.title = title;
    }

    @Override
    public void play() {
        System.out.println("[Factory] Memutar Film layar lebar: " + title);
    }
}