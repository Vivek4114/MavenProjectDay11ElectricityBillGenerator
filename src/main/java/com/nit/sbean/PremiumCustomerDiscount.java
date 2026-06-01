package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("premiumCust")
public class PremiumCustomerDiscount implements DiscountStrategy {

	@Override
	public double calculateDiscount(double amount) {
		 
		return  amount*0.10;
	}

}
