package com.oops.Abstraction;

public interface Animal {
	
	//by defalult public abstract methods
	public static final String ORG_NAME="VCUBE";
	
	public abstract void sound();
	
	public abstract void eat();
	
	public abstract void walk();
	
	//to provide default behavaiour to avoid backward-comoatability we need default methods in interface
	//default methods in interface............
	default void sleep() {
		System.out.println("Animal can sleep most of time night");
	}
	
	default void run() {
		System.out.println("All Animal can run");
	}
	
	//to provide utility constant bheaviour
	//Static mehtods in interface
	
	static void breath() {
		System.out.println("Every Animal must breath to survival!!");
		hello();
	}
	
	
	//private methods
	private static  void hello() {
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
	}
	
	public static void main(String[]args) {
		System.out.println("Hello how are you");
		hello();
	}

}
