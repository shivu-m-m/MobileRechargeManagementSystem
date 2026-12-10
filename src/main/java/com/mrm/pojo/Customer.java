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

    public String getName() { return this.name; }
    public String getMobileNumber() { return this.mobileNumber; }
    public String getOperator() { return this.operator; }

	@Override
	public String toString() {
		return "Customer [name=" + this.name + ", mobileNumber=" + this.mobileNumber + ", operator=" + this.operator + "]";
	}
    
    
}
