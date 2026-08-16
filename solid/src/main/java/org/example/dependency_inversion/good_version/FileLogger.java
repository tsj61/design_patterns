package org.example.dependency_inversion.good_version;

public class FileLogger implements Logger {
    public void log(String message) {
        System.out.println("Logging to file: " + message);
    }
}
