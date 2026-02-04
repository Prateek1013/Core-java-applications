package com.invoice.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtil {
    private static final String ERROR_FILE = "data/errors.txt";

    public static void logError(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ERROR_FILE, true))) {
            String timestamp = LocalDateTime.now().toString();
            writer.write(String.format("[%s] ERROR: %s%n", timestamp, message));
        } catch (IOException e) {
            System.err.println("Failed to write to error log: " + e.getMessage());
        }
    }
    
    // Clear error file at start of run
    public static void clearErrorLog() {
         try (BufferedWriter writer = new BufferedWriter(new FileWriter(ERROR_FILE))) {
            // clear file
        } catch (IOException e) {
            System.err.println("Failed to clear error log: " + e.getMessage());
        }
    }
}
