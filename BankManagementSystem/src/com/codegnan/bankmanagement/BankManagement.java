package com.codegnan.bankmanagement;

import java.util.*;

import com.codegnan.bankprojectservice.BankService;

public class BankManagement {
	public static void main(String[] args) {
		BankService obj = new BankService();
		Scanner sc = new Scanner(System.in);
		int service;
		do {
		System.out.println("Chosse your service\n"
				+ "1.Create Customer\n"
				+ "2.Create Account\n"
				+ "3.Deposit Amount\n"
				+ "4.Withdraw Amount\n"
				+ "5.View Balance\n"
				+ "6.View Account\n"
				+ "7.Exit\n"
				+ "**************************\n");
		
		service = sc.nextInt();
		switch(service) {
		case 1 -> {
			System.out.println("Enter Customer ID: ");
			int id = sc.nextInt();
			System.out.println("Enter name: ");
			String name = sc.next();
			obj.createCustomer(id, name);
		}
		case 2->{
			System.out.println("Enter Account Number: ");
			int acc_no = sc.nextInt();
			System.out.println("Enter Name: ");
			String name = sc.next();
			System.out.println("Enter Customer ID: ");
			int cus_id = sc.nextInt();
			System.out.println("Enter Account Type: ");
			String type = sc.next();
			System.out.println("Balance: ");
			double balance = sc.nextDouble();
			obj.createAccount(acc_no, name,cus_id, type, balance);
		}
		case 3->{
			System.out.println("Enter Account Number: ");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to deposit: ");
			double amount = sc.nextDouble();
			obj.deposit(acc_no, amount);
		}
		case 4->{
			System.out.println("Enter Account Number: ");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to Withdraw: ");
			double amount = sc.nextDouble();
			obj.withdraw(acc_no, amount);
		}
		case 5->{
			System.out.println("Enter Account Number: ");
			int acc_no = sc.nextInt();
			obj.viewBalance(acc_no);
		}
		case 6->{
			System.out.println("Enter Account Number: ");
			int acc_no = sc.nextInt();
			obj.viewProfile(acc_no);
		}
		case 7->{
			System.out.println("Thanks for Choosing Our Bank:)🤗\n Visit Again :)");
		}
		default->{
			System.out.println("Invalid Service");
		}
		}
		
	}
		while(service != 7);
	}

}
