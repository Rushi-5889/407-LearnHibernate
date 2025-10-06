package com.tka.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="BankAccount")

public class BankAcc {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id ;
	@Column
	private String holdername;
	private double balance;
	public BankAcc() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public BankAcc(String holdername, double balance) {
		super();
		this.holdername = holdername;
		this.balance = balance;
	}

	public BankAcc(int id, String holdername, double balance) {
		super();
		this.id = id;
		this.holdername = holdername;
		this.balance = balance;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getHoldername() {
		return holdername;
	}
	public void setHoldername(String holdername) {
		this.holdername = holdername;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "BankAcc [id=" + id + ", holdername=" + holdername + ", balance=" + balance + "]";
	}
	
	

}
