package com.invoice.service;

import com.invoice.model.CustomerSummary;
import com.invoice.util.LoggerUtil;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportGenerator {
    private static final String OUTPUT_FILE = "data/output.txt";

    public void generateReport(List<CustomerSummary> summaries) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            // Header
            writer.write(String.format("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n",
                    "Customer Name", "Orders", "Items", "Gross Total", "Discount", "Net Total"));
            writer.write("-----------------------------------------------------------------------------------------------------------------\n");

            double grandTotal = 0.0;

            for (CustomerSummary summary : summaries) {
                writer.write(String.format("%-20s | %-20d | %-20d | $%-20f | $%-20f | $%-20f%n",
                        summary.getCustomerName(),
                        summary.getNumberOfOrders(),
                        summary.getTotalItems(),
                        summary.getGrossTotal(),
                        summary.getDiscountAmount(),
                        summary.getNetTotal()));
                
                grandTotal += summary.getNetTotal();
            }

            writer.write("-----------------------------------------------------------------------------------------------------------------\n");
            writer.write(String.format("%-110s | $%-20f%n", "GRAND TOTAL", grandTotal));

        } catch (IOException e) {
            LoggerUtil.logError("Failed to write output file: " + e.getMessage());
            System.err.println("Error writing report: " + e.getMessage());
        }
    }
}
