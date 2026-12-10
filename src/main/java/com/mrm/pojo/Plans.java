package com.mrm.pojo;

public class Plans {
	private int planId;
	private String companyName;
	private double price;
	private int validity;
	private String description;
	
	
	public Plans(int planId, String companyName, double price, int validity, String description) {
		super();
		this.planId = planId;
		this.companyName = companyName;
		this.price = price;
		this.validity = validity;
		this.description = description;
	}
	
	public int getPlanId() {
		return planId;
	}
	public void setPlanId(int planId) {
		this.planId = planId;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getValidity() {
		return validity;
	}
	public void setValidity(int validity) {
		this.validity = validity;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@Override
	public String toString() {
	    return String.format("| %-10s | %-15s | %-10s | %-12s | %-40s |", 
	            this.planId, 
	            this.companyName, 
	            this.price, 
	            this.validity, 
	            this.description);
	}

}
