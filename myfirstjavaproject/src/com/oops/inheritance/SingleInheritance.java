package com.oops.inheritance;


//implicity single inheritance
class Animal{
	
	void sound(){
		System.out.println("Animals can talk but make sound!!");
		
	}
	
	void walk(){
		System.out.println("Animals can walk and run!!");
		
	}
	
}


//sinagle inheritance
class Dog extends Animal{
	
	void sound() {
		System.out.println("Dog can sound like bow bow!!");
	}
	
}


//Driver class
public class SingleInheritance {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		Dog d=new Dog();
		d.sound();
		d.walk();
}

}
