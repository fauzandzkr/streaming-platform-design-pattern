package decorator;

import factory.Content;

/**
 * Concrete Decorator untuk meningkatkan kualitas video ke 4K.
 */
public class Resolution4KDecorator extends ContentDecorator {

    public Resolution4KDecorator(Content content) {
        super(content);
    }

    @Override
    public void play() {
        super.play();
        upgradeTo4K();
    }

    private void upgradeTo4K() {
        System.out.println("[Decorator] + Meningkatkan kualitas ke resolusi 4K Ultra HD.");
    }
}