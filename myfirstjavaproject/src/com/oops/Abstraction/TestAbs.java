package com.oops.Abstraction;

public abstract  class TestAbs implements Testin1 {
	
	//abstract method
	
	abstract void welcome();
	
	
	TestAbs(){
		System.out.println("no arg constructors called");
	}
	
	
	{
		System.out.println("instance block called");
	}
	
	static{
		System.out.println("Static block called");
	}
	
	
	
	//normal method
	void method6() {
		System.out.println("concrete method from abstract class");
	}

	@Override
	public void method1() {
		
	}

	@Override
	public void method2() {
		
	}

	@Override
	public void method3() {
		System.out.println("method3 called from TestAbs");
		
	}

	@Override
	public void method4() {
		
	}

	@Override
	public void method5() {
		
	}

}
