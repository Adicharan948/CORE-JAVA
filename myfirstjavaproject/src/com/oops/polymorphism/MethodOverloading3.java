package com.oops.polymorphism;

public class MethodOverloading3 {

	void main(String[] args) {
		
//		MethodOverloading3 t=new MethodOverloading3();
		addition(100, 200);

	}
	
	
	void addition(int a,int b) {
		System.out.println("int a & int b");
	}
	
	void addition(int a,float b) {
		System.out.println("int a & float b");
	}
	
	void addition(float a,float b) {
		System.out.println("float a & float b");
	}
//	
	void addition(float a,int b) {
		System.out.println("float a & int b");
	}

}
