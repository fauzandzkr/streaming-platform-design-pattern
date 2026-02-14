package decorator;

import factory.Content;

/**
 * Abstract class untuk Decorator.
 * Menyimpan referensi ke objek Content yang akan didekorasi.
 * Bagian dari Decorator Pattern (Anggota 2)
 */
public abstract class ContentDecorator implements Content {
    protected Content decoratedContent;

    public ContentDecorator(Content content) {
        this.decoratedContent = content;
    }

    @Override
    public void play() {
        decoratedContent.play();
    }
}