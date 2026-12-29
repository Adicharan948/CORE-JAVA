package com.MultiThreading;

public class Test6 extends Thread {

	public static void main(String[] args) {
		
	
		System.out.println("main");
		Thread.currentThread().setName("sai");
		Thread.currentThread().setPriority(MAX_PRIORITY);;
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		System.out.println(Thread.currentThread());
		Test6 t=new Test6();
		t.start();
	
	}

	
	@Override
	public void run() {
		Thread.currentThread().setName("ram");
		Thread.currentThread().setPriority(7);;
		System.out.println(Thread.currentThread());
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		System.out.println("run");
	}
}
