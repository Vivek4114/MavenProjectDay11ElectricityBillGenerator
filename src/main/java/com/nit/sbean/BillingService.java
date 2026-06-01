package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("billingService")
public class BillingService {
	 
	DiscountStrategy strategy;
	
	public void setStrategy(DiscountStrategy strategy) {
		this.strategy = strategy;
	}


	public void generateBill(double amount) {
		 System.out.println("Total Bill : "+ amount);
		 System.out.println("Discount Applied : "+ strategy.calculateDiscount(amount));
		 System.out.println("Payable Amount : "+ (amount - strategy.calculateDiscount(amount)));
	}

}
