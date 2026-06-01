package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("regularCust")
public class RegularCustomerDiscount implements DiscountStrategy {

	@Override
	public double calculateDiscount(double amount) {
		return  amount * 0.05;
	}

}
