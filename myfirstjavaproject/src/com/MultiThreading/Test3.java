//1.Create a class named TestThread extending Thread.
//Override the run() method.
//Create one object.
//Call start() two times on the same object.
//Observe the output.
//Identify the exception generated.
//Explain why the same thread object cannot be started twice.



package com.MultiThreading;

public class Test3 extends Thread {

	public static void main(String[] args) {
		Test3 t=new Test3();
		t.start();
		t.start();
		System.out.println("main");

	}
	
	public void run() {
		System.out.println("run");
		
	}

}


//Identify the exception generated.
//java.lang.IllegalThreadStateException
