package facade;

import factory.*;
import decorator.*;
import observer.*;
import builder.UserProfile;
import proxy.ContentProxy;

public class ContentService {
    private NotificationService notificationService;

    public ContentService() {
        this.notificationService = new NotificationService();
    }

    public void playContent(UserProfile user, String title) {
        System.out.println(" 🔄 Processing: Menyiapkan Konten...");

        // 1. Factory
        ContentFactory factory = new ContentFactory();
        Content content = factory.createContent("movie", title);

        if (content != null) {
            // 2. Decorator
            content = new SubtitleDecorator(content);
            if (user.isPremium()) {
                content = new Resolution4KDecorator(content);
            }

            // 3. Proxy & Execution
            Content secureContent = new ContentProxy(content, user);
            secureContent.play();

            // 4. Observer
            notificationService.addObserver(new UserObserver(user.getUsername()));
            notificationService.notifyAllObservers("Mulai menonton '" + title + "'");
        }
    }
}