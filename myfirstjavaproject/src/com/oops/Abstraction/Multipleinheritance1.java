package com.oops.Abstraction;

interface In1{
	void method1();
	
	void method2();
}

interface In2{
	void method2();
	
	void method3();
}

interface In3 extends In1,In2{
	

}

class TestIn implements In3{

	@Override
	public void method1() {
		System.out.println("method1");
		
	}

	@Override
	public void method2() {
		System.out.println("method2");		
	}

	@Override
	public void method3() {
		System.out.println("method3");
		
	}
	
}

public interface Multipleinheritance1 {
	
	
	public static void main(String[]args) {
		
		System.out.println("main method Started");
		
		In3 t1=new TestIn();
		t1.method1();
		t1.method2();
		t1.method3();
		
		System.out.println("main method ended");
	}

}
