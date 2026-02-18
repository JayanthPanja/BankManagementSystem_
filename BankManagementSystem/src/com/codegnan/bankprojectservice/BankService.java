package com.codegnan.bankprojectservice;

import java.util.HashMap;

import com.codegnan.bankproject.Account;
import com.codegnan.bankproject.CurrentAccount;
import com.codegnan.bankproject.Customer;
import com.codegnan.bankproject.SavingsAccount;

public class BankService {
	HashMap<Integer, Customer> customers = new HashMap<Integer, Customer>();
	HashMap<Integer, Account> accounts = new HashMap<Integer, Account>();

	public void createCustomer(int id, String name) {
		Customer customer = new Customer(id, name);
		customers.put(id, customer);
		System.out.println("Customer created Successfully :)");
	}

	public void createAccount(int acc_no, String name, int cus_id, String type, double balance) {
		if (customers.containsKey(cus_id)) {
			if (type.equalsIgnoreCase("savings")) {
				Account account = new SavingsAccount(acc_no, name, customers.get(cus_id), balance);
				accounts.put(acc_no, account);
				System.out.println("Savings Account Created Successfully...");
			} else {
				if (type.equalsIgnoreCase("current")) {
					Account account = new CurrentAccount(acc_no, name, customers.get(cus_id), balance);
					accounts.put(acc_no, account);
					System.out.println("Current Account Created successfully...");
				} else {
					System.out.println("Invalid Account Type :(");
				}
			}
		}

	}

	public void deposit(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account =  accounts.get(acc_no);
			account.deposit(amount);
			System.out.println("Deposited Successfully...💵 Present Balance is: "+account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number....");
		}
		
	}

	public void withdraw(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account =  accounts.get(acc_no);
			if(account.withdraw(amount)) {
				System.out.println("Withdraw Successfully...💵 Present Balance is: "+account.getBalance());
			}
			//System.out.println("Deposited Successfully...💵 Present Balance is: "+account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number....");
		}
		
	}

	public void viewBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account =  accounts.get(acc_no);
			//account.deposit(amount);
			System.out.println("Present Balance is💵: "+account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number....");
		}
		
	}

	public void viewProfile(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account =  accounts.get(acc_no);
			System.out.println(account);
			//account.deposit(amount);
			//System.out.println("Present Balance is💵: "+account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number....");
		}
		
	}

}
