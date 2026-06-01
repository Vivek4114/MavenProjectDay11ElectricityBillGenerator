package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("elitecust")
public class EliteCustomerDiscount implements DiscountStrategy {

	@Override
	public double calculateDiscount(double amount) {
		 
		return  amount*0.15;
	}

}
