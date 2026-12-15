package com.oops.polymorphism;

//byte   short   int   long   float  double  
public class MethodOverloading2 {

	public static void main(String[] args) {
		
		MethodOverloading2 t=new MethodOverloading2();
		t.add();
//		t.add(10);
//		t.add(10L);
//		
		
		t.add('A');// char will convert to int  but int will not to char while calling methods....

	}
	
	void add() {
		System.out.println("add method called");
	}
	
	void add(int a) {
		System.out.println("one-arg int add method called");
	}
	
	void add(long a) {
		System.out.println("one-arg long add method called");
	}
	
	void add(float a) {
		System.out.println("one-arg float add method called");
	}
	
	void add(double a) {
		System.out.println("one-arg float add method called");
	}
	


	

}
