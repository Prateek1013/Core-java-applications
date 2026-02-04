package com.invoice.service;

import com.invoice.model.Order;
import com.invoice.util.LoggerUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class FileParser {

    public List<Order> parseFile(String filePath) throws IOException {
        List<Order> orders = new ArrayList<>();
        
        // Check if file exists
        java.io.File file = new java.io.File(filePath);
        if (!file.exists()) {
            throw new java.io.FileNotFoundException("Input file not found: " + filePath);
        }

        // Reset error log for new run
        LoggerUtil.clearErrorLog();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue; // Skip empty lines
                }
                
                try {
                    Order order = parseLine(line);
                    orders.add(order);
                } catch (Exception e) {
                    LoggerUtil.logError(String.format("Line %d: %s - %s", lineNumber, e.getMessage(), line));
                }
            }
        }
        
        return orders;
    }

    private Order parseLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid record format. Expected 6 fields, found " + parts.length);
        }

        String orderId = parts[0].trim();
        String customerName = parts[1].trim();
        String productName = parts[2].trim();
        
        if (orderId.isEmpty() || customerName.isEmpty() || productName.isEmpty()) {
             throw new IllegalArgumentException("Mandatory fields (ID, Name, Product) cannot be empty");
        }

        int quantity;
        try {
            quantity = Integer.parseInt(parts[3].trim());
            if (quantity <= 0) {
                 throw new IllegalArgumentException("Quantity must be positive");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid quantity format");
        }

        double unitPrice;
        try {
            unitPrice = Double.parseDouble(parts[4].trim());
            if (unitPrice < 0) {
                 throw new IllegalArgumentException("Unit price cannot be negative");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid unit price format");
        }

        LocalDate orderDate;
        try {
            orderDate = LocalDate.parse(parts[5].trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format (expected YYYY-MM-DD)");
        }

        return new Order(orderId, customerName, productName, quantity, unitPrice, orderDate);
    }
}
