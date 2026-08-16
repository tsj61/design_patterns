package org.example.dependency_inversion.bad_version;

public class NotificationService {
    private final FileLogger fileLogger = new FileLogger();

    public void notify(String message) {
        fileLogger.log(message);
        System.out.println("Notification sent: " + message);
    }
}

