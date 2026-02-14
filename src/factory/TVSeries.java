package factory;

/**
 * Implementasi nyata untuk konten berupa Serial TV
 */
public class TVSeries implements Content {
    private String title;

    public TVSeries(String title) {
        this.title = title;
    }

    @Override
    public void play() {
        System.out.println("[Factory] Memutar Serial TV: " + title + " (Episode 1)");
    }
}