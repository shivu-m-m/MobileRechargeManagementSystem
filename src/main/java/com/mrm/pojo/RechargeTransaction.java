package com.mrm.pojo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class RechargeTransaction {
    private final String transactionId;
    private final Customer customer;
    private final Plans plan;
    private final LocalDateTime transactionTime;
    private final double amount;

    public RechargeTransaction(Customer customer, Plans plan) {
        this.transactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.customer = customer;
        this.plan = plan;
        this.transactionTime = LocalDateTime.now();
        this.amount = plan.getPrice();
    }

    public String getTransactionId() { return transactionId; }
    public Customer getCustomer() { return customer; }
    public Plans getPlan() { return plan; }
    public double getAmount() { return amount; }
    public String getFormattedTime() {
        return transactionTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
    }
}
