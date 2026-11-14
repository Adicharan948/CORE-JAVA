package com.oops.Encapsulation;

public class Account {

	private String name;
	private long Accountnumber;
	private double balance;

	public void setname(String name) {
		this.name = name;
	}

	public String getname() {
		return name + " yes bank" ;
	}

	public void setAccountnumber(long Accountnumber) {
		this.Accountnumber = Accountnumber;
	}

	public long getAccountnumber() {
		return Accountnumber;
	}

	public void setbalance(double balance) {
		if (balance > 0) {
			this.balance = balance;
		} else {
			System.out.println("Inavlid balanace");
		}
	}

	public double getbalance() {
		return balance;
	}

}
