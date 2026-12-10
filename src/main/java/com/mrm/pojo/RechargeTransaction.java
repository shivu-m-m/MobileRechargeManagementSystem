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

    public String getTransactionId() { return this.transactionId; }
    public Customer getCustomer() { return this.customer; }
    public Plans getPlan() { return this.plan; }
    public double getAmount() { return this.amount; }
    public String getFormattedTime() {
        return this.transactionTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
    }
    
    @Override
    public String toString() {
        String formattedTime = this.transactionTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        
        
        String custInfo = this.customer.getName() + " (" + this.customer.getMobileNumber() + ")";
        String planInfo = this.plan.getCompanyName() + " - ID:" + this.plan.getPlanId();

        return String.format("| %-15s | %-25s | %-18s | %-22s | %-10s |", 
                this.transactionId, 
                custInfo, 
                planInfo, 
                formattedTime, 
                this.amount);
    }


}
