package com.tka.dao;



import org.hibernate.Session;

import org.hibernate.Transaction;

import com.tka.entity.BankAcc;
import com.tka.utility.HibernatUtility;
import java.util.List;
import org.hibernate.query.Query;

public class AccountDao {
	
	public void saveAccount(BankAcc account) {
		Transaction tx = null;
		try (Session session = HibernatUtility.getSessionFactory().openSession()){
			tx = session.beginTransaction();
			session.save(account);
			tx.commit();
			
			
		}catch(Exception e) {
			  if (tx != null && tx.isActive()) {
		            tx.rollback();
		        }
		        e.printStackTrace();
		}
		
	}
	
	public void deposit (int accountID,double amount) {
		Transaction tx = null;
		try (Session session = HibernatUtility.getSessionFactory().openSession()){
			tx = session.beginTransaction();
			
			BankAcc acc =session.get(BankAcc.class, accountID);
			if (acc != null) {
				acc.setBalance(acc.getBalance()+amount);
				session.update(acc);
			}
			tx.commit();
			session.close();
		
	}
		
	}
	
	public void withdraw(int accountID ,double amount) {
		Transaction tx = null;
		try (Session session = HibernatUtility.getSessionFactory().openSession()){
			tx = session.beginTransaction();
			 
			BankAcc  acc = session.get(BankAcc.class, accountID );
			if(acc != null&& acc.getBalance() >=amount) {
				acc.setBalance(acc.getBalance() - amount);
				session.update(acc);
				
			}else {
				System.out.println("Insufficient Balance or Account not found ");
			}
			tx.commit();
			session.close();
			
			
			
			
		}
	}
	public void Balance(int accountID) {
		Transaction tx =  null;
		try(Session  session = HibernatUtility.getSessionFactory().openSession()){
			tx = session.beginTransaction();
			BankAcc acc = session.get(BankAcc.class, accountID);
			
			if(acc != null) {
				System.out.println("Current Balance: " + acc.getBalance());
			}else {
				
				System.out.println("Account not found ");
			}
		}
			catch (Exception e) {
				  if (tx != null && tx.isActive()) {
			            tx.rollback();
			           
			        }
				  e.printStackTrace();
				
			
			}
		
		}
	
	public void updateAccount(BankAcc account) {
		
		Transaction tx = null;
		try (Session session = HibernatUtility.getSessionFactory().openSession()){
			tx = session.beginTransaction();
			session.update(account);
			tx.commit();
			
			
		}catch(Exception e) {
			  if (tx != null && tx.isActive()) {
		            tx.rollback();
		        }
		        e.printStackTrace();
		}
	}
	
	
	

	 public BankAcc getAccountById(int id) {
		 try (Session session = HibernatUtility.getSessionFactory().openSession()){
			 return session.get(BankAcc.class, id);
		 }
	 }
	 
	 public List<BankAcc> getAllAccounts() {
		    try (Session session = HibernatUtility.getSessionFactory().openSession()) {
		        Query<BankAcc> query = session.createQuery("from BankAcc", BankAcc.class);
		        return query.list();
		    }
		}

	 public void updateAccount(int id, String holdername, double balance) {
		// TODO Auto-generated method stub
		
	 }
	 

}