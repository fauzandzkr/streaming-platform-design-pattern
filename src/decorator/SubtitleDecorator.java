package decorator;

import factory.Content;

/**
 * Concrete Decorator untuk menambahkan fitur Subtitle.
 */
public class SubtitleDecorator extends ContentDecorator {

    public SubtitleDecorator(Content content) {
        super(content);
    }

    @Override
    public void play() {
        super.play();
        addSubtitle();
    }

    private void addSubtitle() {
        System.out.println("[Decorator] + Menambahkan Subtitle Bahasa Indonesia.");
    }
}