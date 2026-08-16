package org.example.dependency_inversion.bad_version;

public class FileLogger {
    public void log(String message) {
        System.out.println("Logging to file: " + message);
    }
}
