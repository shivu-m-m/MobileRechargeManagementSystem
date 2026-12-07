package com.mrm.pojo;

public class Customer {
    private final String name;
    private final String mobileNumber;
    private final String operator;

    public Customer(String name, String mobileNumber, String operator) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.operator = operator;
    }

    public String getName() { return name; }
    public String getMobileNumber() { return mobileNumber; }
    public String getOperator() { return operator; }
}
