package com.oops.polymorphism;


//var arg method 
public class MethodOverloading6 {

	void main(String[] args) {
		
		System.out.println("Main method Started");
		addition(10);
		addition(10,20);
		addition(10,20,30);
		addition(10,20,30,40);
		addition(10,20,30,40,50);
		addition(10,20,30,40,50,60);
		addition(10,20,30,40,50,60,70);
		addition(10,20,30,40,50,60,70,80);

	}
	//var arg method 
	//var arg must be last parameter
	void addition(int...values) {
		int sum=0;
		for(int i:values) {
			sum=sum+i;
		}
		System.out.println("sum is:"+sum);
		
	}

}
