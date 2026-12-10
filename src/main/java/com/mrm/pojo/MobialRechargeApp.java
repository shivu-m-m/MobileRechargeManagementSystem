package com.mrm.pojo;

import java.util.List;
import java.util.Scanner;

import com.mrm.service.*;

public class MobialRechargeApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int ch=0;
		do {
			System.out.println("1.Mobile Recharge");
			System.out.println("2.View Recharge Plans");
			System.out.println("3.Exit");
			System.out.print("Enter Choice : ");
			ch=sc.nextInt();
			switch (ch) {
			case 1:
				Customer customer=readCustomerDetails();
				if(customer.getName()!=null && customer.getMobileNumber()!=null && customer.getOperator()!=null) {
					int planId=readRechargePlans(customer.getOperator());
					Plans plan=new PlansService().returnPlan(planId);
					if(plan==null) {
						System.out.println("Invalid Recharge ID .");
						break;
					}else {
						RechargeTransaction trans=new RechargeTransaction(customer,plan );	
						printlTransaction(trans);
						break;
					}
				}else {
					System.out.println("Enter All Details.");
					break;
				}
			case 2:
				List<Plans> plans=new PlansService().readAllPlans();
				printPlans(plans);
				break;
			case 3:
				System.out.println("Thank You 🙏");
				return;
			default :
				System.out.println("Invalid Choice");
				break;
			}
		}while(ch!=3);
		

	}
	public static Customer readCustomerDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Customer Name : ");
		String name=sc.nextLine().trim();
		System.out.print("Enter Phone Number : ");
		String phoneNo=sc.next().trim();
		System.out.print("Enter operator (Ex: jio,airtel,vi,BSNL) : ");
		String operator=sc.next().trim();
		Customer customer=new Customer(name, phoneNo, operator);
		return customer ;
	}
	
	public static int readRechargePlans(String operator) {
		PlansService service=new PlansService();
		Scanner sc=new Scanner(System.in);
		List<Plans> plans=service.getPlansForOperator(operator);
		printPlans(plans);
		System.out.print("Enter Plan ID : ");
		int id=sc.nextInt();
		for(int i=0;i<plans.size();i++) {
			if(plans.get(i).getPlanId()==id) {
				return id;
			}
		}
		return 0;
	}
	public static void printPlans(List<Plans> plans) {
		String border = "+------------+-----------------+------------+--------------+------------------------------------------+";
		String header = String.format("| %-10s | %-15s | %-10s | %-12s | %-40s |", 
		                              "Plan ID", "Company Name", "Price", "Validity", "Description");

		System.out.println(border);
		System.out.println(header);
		System.out.println(border);
		for(Plans plan : plans) {
			System.out.println(plan);
		}
		System.out.println(border);
	}
	public static void printlTransaction(RechargeTransaction tra) {
		String border = "+-----------------+---------------------------+--------------------+------------------------+------------+";
		String header = String.format("| %-15s | %-25s | %-18s | %-22s | %-10s |", 
		                              "Transaction ID", "Customer (Mobile)", "Plan", "Transaction Time", "Amount");

		System.out.println(border);
		System.out.println(header);
		System.out.println(border);
		System.out.println(tra);
		System.out.println(border);

	}

}
