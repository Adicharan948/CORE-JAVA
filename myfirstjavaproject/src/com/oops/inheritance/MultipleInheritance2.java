package com.oops.inheritance;

//Diamond problem with constructors

class TestA {

}

class TestB {
	TestB() {
		System.out.println("TestB constructor called");

	}

}

//- Syntax error on token ",", { expected
//	- Syntax error, insert "}" to complete Block

//class TestC extends TestB.TestA {
//	TestC() {
//		super();
//		System.out.println("TestC constructor called");
//
//	}
//
//}

//Driver class
public class MultipleInheritance2 {

	public static void main(String[] args) {
		System.out.println("main method Started");

//		TestC c1 = new TestC();

		System.out.println("main method ended");

	}

}
