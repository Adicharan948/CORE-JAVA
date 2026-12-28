package com.MultiThreading;

public class CHARAN implements Runnable{

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		System.out.println("main");
		CHARAN c=new CHARAN ();
		Thread t=new Thread(c);
		t.start();

	}

	
	@Override
	public void run() {
	System.out.println(Thread.currentThread());
		System.out.println("run");
		
	}

}
