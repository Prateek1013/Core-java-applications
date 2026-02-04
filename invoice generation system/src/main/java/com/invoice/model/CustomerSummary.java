package com.invoice.model;

public class CustomerSummary {
    private String customerName;
    private int numberOfOrders;
    private int totalItems;
    private double grossTotal;
    private double discountAmount;
    private double netTotal;

    public CustomerSummary(String customerName) {
        this.customerName = customerName;
    }

    public void addOrder(Order order) {
        this.numberOfOrders++;
        this.totalItems += order.getQuantity();
        
        double lineTotal = order.getLineTotal();
        this.grossTotal += lineTotal;
        
        if (lineTotal > 500) {
            this.discountAmount += lineTotal * 0.10;
        }
    }
    
    public void calculateFinalTotals() {
        this.netTotal = this.grossTotal - this.discountAmount;
    }

    // Getters for Report
    public String getCustomerName() { return customerName; }
    public int getNumberOfOrders() { return numberOfOrders; }
    public int getTotalItems() { return totalItems; }
    public double getGrossTotal() { return grossTotal; }
    public double getDiscountAmount() { return discountAmount; }
    public double getNetTotal() { return netTotal; }
}
