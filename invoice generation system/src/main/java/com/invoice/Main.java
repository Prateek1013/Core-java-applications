package com.invoice;

import com.invoice.model.CustomerSummary;
import com.invoice.model.Order;
import com.invoice.service.FileParser;
import com.invoice.service.OrderProcessor;
import com.invoice.service.ReportGenerator;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Invoice Generation System...");

        String inputFile = "data/input.txt";
        
        // 1. Parse File
        System.out.println("Reading input file: " + inputFile);
        FileParser parser = new FileParser();
        List<Order> orders;
        try {
            orders = parser.parseFile(inputFile);
        } catch (java.io.IOException e) {
            System.err.println("CRITICAL ERROR: " + e.getMessage());
            System.err.println("Exiting application.");
            return;
        }
        System.out.println("Parsed " + orders.size() + " valid orders.");

        // 2. Process Orders
        System.out.println("Processing orders...");
        OrderProcessor processor = new OrderProcessor();
        List<CustomerSummary> summaries = processor.processOrders(orders);
        System.out.println("Generated summaries for " + summaries.size() + " customers.");

        // 3. Generate Report
        System.out.println("Generating report...");
        ReportGenerator generator = new ReportGenerator();
        generator.generateReport(summaries);
        System.out.println("Report generated successfully at 'data/output.txt'.");
        
        System.out.println("Process completed.");
    }
}
