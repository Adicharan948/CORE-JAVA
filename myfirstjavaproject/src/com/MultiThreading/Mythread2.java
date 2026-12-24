package com.MultiThreading;

public class Mythread2 extends Thread {

	public static void main(String[] args) {
		System.out.println("Main Method Started:");
		System.out.println(Thread.currentThread());
		
		 Mythread1 m=new  Mythread1();
		 m.start();
		 
		 for(int i=0;i<=10;i++) {
			 System.out.println("main");
		 }
		 

	}
	
	public void run() {
		for(int i=0;i<=10;i++) {
		System.out.println("run");
		}
		
	}

}
