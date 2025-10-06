package com.tka.Service;


import com.tka.dao.AccountDao;
import com.tka.entity.BankAcc;
import java.util.List;

public class AccountService {
	private AccountDao dao = new AccountDao();
	 public void createAccount(String holdername ,double balance) {
		 
		 BankAcc acc = new BankAcc(holdername,balance);
		 dao.saveAccount(acc);
		 System.out.println("Account created "+acc);
		 
		 
	 }
	 public  void deposit(int accountID ,double amount) {
		 dao.deposit(accountID, amount);
		 
	 }
	 public  void withdraw(int accountID ,double amount) {
		 dao.withdraw(accountID, amount);
	 }
	 public void BalanceEnquiry(int accountID) {
		 dao.Balance(accountID);
	 }
	 
	 public void updateAccount(int id ,String holdername,double balance) {
		 dao.updateAccount(id, holdername, balance);
	 }
	 
	 public void showAccount(int id ) {
		 BankAcc acc = dao.getAccountById(id);
		 if (acc != null)
			 System.out.println(acc);
		 else System.out.println("Account not found ");
		 
		 
	 }
	
		
	 
	 public void showAllAccountIds() {
		    List<BankAcc> accounts = dao.getAllAccounts();
		    if (accounts.isEmpty()) {
		        System.out.println("No accounts found.");
		    } else {
		        System.out.println("All Account IDs:");
		        for (BankAcc acc : accounts) {
		            System.out.println(acc.getId()+", "+acc.getHoldername()+", "+acc.getBalance());
		        }
		    }
		}

	
}