package com.oops.polymorphism;

public class MethodOverloading4 {

	void main(String[] args) {
		System.out.println("main method Started");

		info("srini");
//		info(null);

		System.out.println("main method ended");

	}
	
	void info(Integer i) {
		System.out.println("Integer method called");
	}

	void info(String s) {
		System.out.println("String method called");
	}

	void info(Object o) {
		System.out.println("object method called");
	}

}
