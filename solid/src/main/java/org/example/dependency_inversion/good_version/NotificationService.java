package org.example.dependency_inversion.good_version;

public class NotificationService {
    private final Logger logger;

    public NotificationService(Logger logger) {
        this.logger = logger;
    }

    public void notify(String message) {
        logger.log(message);
        System.out.println("Notification sent: " + message);
    }
}

