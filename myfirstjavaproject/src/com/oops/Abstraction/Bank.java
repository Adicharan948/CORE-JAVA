package com.oops.Abstraction;

public interface Bank {
	
public static final String BANK_NAME="VCUBE BANK";

public static final double MINIMUM_BALANCE=1000.0;
	
	public abstract void deposit();
	
	public abstract void withdrawl();
	
	public abstract void checkbalance();
	
	
	default void accounttype() {
		System.out.println("savings account");
		SecurityMessage();
	}
	
	default void Internetbanking() {
		System.out.println("Internet Banking also available");
		SecurityMessage();
		displayMessage();
	}
	
	
	static void BankRules() {
		System.out.println("Min balance is:"+MINIMUM_BALANCE);
	}
	
	static void BankName() {
		System.out.println("Bank name is:"+BANK_NAME);
	}
	
	private void SecurityMessage() {
		System.out.println("Beware of scams");
	}
	
	private static void displayMessage() {
		System.out.println("Dont share otp");
	}

	


}
