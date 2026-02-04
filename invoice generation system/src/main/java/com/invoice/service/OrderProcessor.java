package com.invoice.service;

import com.invoice.model.CustomerSummary;
import com.invoice.model.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderProcessor {

    public List<CustomerSummary> processOrders(List<Order> orders) {
        Map<String, CustomerSummary> summaryMap = new HashMap<>();

        for (Order order : orders) {
            summaryMap.putIfAbsent(order.getCustomerName(), new CustomerSummary(order.getCustomerName()));
            CustomerSummary summary = summaryMap.get(order.getCustomerName());
            summary.addOrder(order);
        }

        List<CustomerSummary> summaries = new ArrayList<>(summaryMap.values());
        // Calculate final net totals for all summaries
        for (CustomerSummary summary : summaries) {
            summary.calculateFinalTotals();
        }
        
        return summaries;
    }
}
