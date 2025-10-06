package com.tka.controller;

import java.util.Scanner;

import com.tka.Service.AccountService;

public class AccountController {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean incontinue = true;
		
		try {
	do{AccountService Service = new AccountService();
		 System.out.println("0. Exit \n 1. Show Account \n 2. Create Account \n 3. Deposit \n 4. Withdraw \n 5. Balance Enquiry \n 6. Update Account \n 7. Show All Account IDs");
		
		 int choice=sc.nextInt();
		switch(choice) {
		case 0:{
			incontinue = false;
			System.out.println("Thank you for using our services");
			System.exit(0);
			break;
		}
		case 1:{
			System.out.println("Enter Account ID");
			Service.showAccount(sc.nextInt());
			
			break;}
		case 2: {
			System.out.println("Enter Holder Name and Initial Balance");
		
			Service.createAccount(sc.next(), sc.nextDouble());
			break;
			}
		
		case 3: {
			System.out.println("Enter Account ID and Amount to be deposited");
			Service.deposit(sc.nextInt(), sc.nextDouble());
			break;
		}
		case 4: {
			System.out.println("Enter Account ID and Amount to be withdraw");
			
			Service.withdraw(sc.nextInt(), sc.nextDouble());
		break;
		}
		case 5:{
			System.out.println("Enter Account ID for Balance Enquiry");
	
			Service.BalanceEnquiry(sc.nextInt());
			break;
		}
		case 6:{
			System.out.println("Enter Account ID for Update Account");
			int id = sc.nextInt();
			System.out.println("Enter new Holder Name and new Balance");
			String name = sc.next();
			double balance = sc.nextDouble();
			Service.updateAccount(id,name,balance);
			break;
		}
		case 7: {
			Service.showAllAccountIds();
			break;
		}
		default : System.out.println("Invalid choice");
		}
		 
		}while(incontinue);
		 System.out.println("Termate........");
		
	}catch(Exception e) {
		System.out.println("Invalid Input, Terminating....");
		}
		
	}
	}