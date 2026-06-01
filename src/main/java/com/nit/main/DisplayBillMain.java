package com.nit.main;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.BillingService;
import com.nit.sbean.DiscountStrategy;
import com.nit.sbean.EliteCustomerDiscount;
import com.nit.sbean.PremiumCustomerDiscount;
import com.nit.sbean.RegularCustomerDiscount;

public class DisplayBillMain {
	public static void main(String[] args) {

		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		BillingService bs = ctx.getBean(BillingService.class);
		DiscountStrategy discountStrategy = null;
		System.out.println("============select Your choice =====================");
		System.out.println("1.Regular\n2.Premium\n3.Elite");
		System.out.print("Enter the Choice : \t");
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();

		switch (choice) {

		case 1:
			System.out.println("Regular Customer");
			discountStrategy = ctx.getBean(RegularCustomerDiscount.class);
			break;
		case 2:
			System.out.println("Premium Customer");
			discountStrategy = ctx.getBean(PremiumCustomerDiscount.class);
			break;
		case 3:
			System.out.println("Elite Customer");
			discountStrategy = ctx.getBean(EliteCustomerDiscount.class);
			break;
		default:
			System.out.println("invalid Choice");
			;
		}

		bs.setStrategy(discountStrategy);
		bs.generateBill(1000);

	}
}
