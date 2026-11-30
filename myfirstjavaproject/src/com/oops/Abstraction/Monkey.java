package com.oops.Abstraction;

public class Monkey implements Animal {
	
	public void run() {
		System.out.println("Monkey can also jump");
	}

	@Override
	public void sound() {
		System.out.println("Kichhhh kichhhhh");
		
	}

	@Override
	public void eat() {
		System.out.println("eat bananes like more");
		
	}

	@Override
	public void walk() {
		System.out.println("can walk and run ");
		
	}

}
