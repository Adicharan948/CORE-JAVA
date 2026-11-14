package com.oops.Encapsulation;

public class TestAccount {

	public static void main(String[] args) {
		
		 Account a= new  Account();
		 
		 a.setAccountnumber(123456765);
		 a.setname("saibaba");
		 a.setbalance(10000);
		 
		 System.out.println(a.getname());
		 System.out.println(a.getAccountnumber());
		 System.out.println(a.getbalance());
	}
		

}
