package com.MultiThreading;

public class Mythread1 extends Thread {

	public static void main(String[] args) {
		System.out.println("Main Method Started:");
		System.out.println(Thread.currentThread());
		
		 Mythread1 m=new  Mythread1();
		 m.start();
		 
		 System.out.println("main");

	}
	
	public void run() {
		System.out.println("run");
	}

}
