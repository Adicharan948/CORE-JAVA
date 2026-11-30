package com.oops.Abstraction;

//Driver class

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("Welcome to Animal Park");
		
		System.out.println("Cat INFO************************");
		//child object parent reference is upcasirtng
		Animal c=new Cat();
		c.sound();
		c.eat();
		c.walk();
		c.sleep();
		c.run();
		Animal.breath();
//		c.breath();
		
		
		System.out.println("Dog INFO************************");
		Animal d=new Dog();
		d.eat();
		d.sound();
		d.walk();
		d.sleep();
		d.run();
		Animal.breath();
		
		System.out.println("Monkey INFO************************");
		Animal M=new Monkey();
		M.eat();
		M.sound();
		M.walk();
		M.sleep();
		M.run();
		Animal.breath();

	}

}
