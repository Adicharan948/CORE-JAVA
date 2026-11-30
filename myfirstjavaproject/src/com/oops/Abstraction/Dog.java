package com.oops.Abstraction;

public class Dog implements Animal {
	
	public void sleep() {
		System.out.println("Dogs won't sleep at night and helps security");
		
	}

	@Override
	public void sound() {
		System.out.println("Dog sound like Bow!!");
		
	}

	@Override
	public void eat() {
		System.out.println("Dog can eat anything");
		
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and can run");
		
	}
	

}
