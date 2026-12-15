package com.ExceptionHandling;

public class Trycatchfinally {

	public static void main(String[] args) {
		
		
		try {
			System.out.println("in try");
			System.out.println(10/0);
			
		}catch(Exception e) {
			System.out.println("in catch");
			e.printStackTrace();
		}finally {
			System.out.println("in finally");
		}

	}

}
