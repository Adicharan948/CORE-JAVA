 package com.oops.Abstraction;

 
 //CAT IS A ANIMAL IS-A RELATIONSHIP
public class Cat implements Animal {
	
	@Override
	public void sound() {
		System.out.println("cat sound like Meow Meow");
		
	}
	
	@Override
	public void eat() {
		System.out.println("cat can eat rat!!");
		
	}
	
	@Override
	public void walk() {
		System.out.println("cat can walk cat-walk!!");
		
	}

}
