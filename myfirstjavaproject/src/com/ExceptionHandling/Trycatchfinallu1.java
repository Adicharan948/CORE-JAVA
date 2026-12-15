package com.ExceptionHandling;

public class Trycatchfinallu1 {

	public static void main(String[] args) {
		System.out.println("Main method Started");

		try {
			System.out.println("in try-1");
			try {
				System.out.println("in try-2");
				System.out.println(10 / 0);
			} catch (Exception e) {
				System.out.println("in catch-2");
			} finally {
				System.out.println("finally-2");
			}
		} catch (Exception e) {
			System.out.println("in catch-1");
		} finally {
			System.out.println("finally -1");
		}
		try {
			System.out.println("in try -4");
			System.out.println(10 / 0);
		} catch (Exception e) {
			System.out.println("in catch-4");
		} finally {
			System.out.println("finally-4");
		}try {
			System.out.println("in try-3");
		} catch (Exception e) {
			System.out.println("in catch-3");
			
		System.out.println("Main method endeed");
	}
	}

}
