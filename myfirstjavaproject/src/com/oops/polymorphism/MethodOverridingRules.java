package com.oops.polymorphism;


////RULE NO 5
////static methods
//
//class TestA{
//	public static void main(String[] args) {
//		System.out.println("main method started from TestA");
//
//	}
//	
//}
//
//class TestB extends TestA{
//	public static void main(String[] args) {
//		System.out.println("main method started from TestB");
//
//	}
//	
//}


//rule no 8 abstract class releated

abstract class TestA{
	public static void main(String[] args) {
		System.out.println("main method started from TestA");
	}
	abstract void hello();
	
}

abstract class TestB extends TestA{
	public static void main(String[] args) {
		System.out.println("main method started from TestB");
	}
	
	@Override
	void hello() {
		System.out.println("Hello !!");
		
	}
	
}

abstract class TestC extends TestB{
	
	@Override
	abstract void hello();
	
}



public class MethodOverridingRules {

	public static void main(String[] args) {

	}

}
