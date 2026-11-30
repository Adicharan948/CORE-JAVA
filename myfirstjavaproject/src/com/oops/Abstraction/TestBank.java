package com.oops.Abstraction;

public class TestBank {

	public static void main(String[] args) {
		System.out.println("main method Started");
		
		System.out.println("SBI INFO************");
		
		SBI s=new SBI();
		s.deposit();
		s.withdrawl();
		s.checkbalance();
		s.accounttype();
		s.Internetbanking();
		Bank.BankName();
		Bank.BankRules();
		
		System.out.println("HDFC INFO************");
		
		HDFC h=new HDFC();
		h.deposit();
		h.withdrawl();
		h.checkbalance();
		h.accounttype();
		h.Internetbanking();
		Bank.BankName();
		Bank.BankRules();
		

	}

}