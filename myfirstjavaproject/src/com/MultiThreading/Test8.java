package com.MultiThreading;


//yeild() method
public class Test8 extends Thread {

	public static void main(String[] args) {
		
		for(int i=0;i<=10;i++) {
			System.out.println("main:"+i);
			
			}
		
		Test8 t=new Test8 ();
		//t.setDaemon(true);
		t.start();
		
		

	}
	
	@Override
	public void run() {
		
		Thread.yield();
		for(int i=0;i<=10;i++) {
		System.out.println("run:"+i);
		}
		
		
	}

}
