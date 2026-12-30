package com.MultiThreading;


//DAEMON THREAD
public class Test7 extends Thread {

	public static void main(String[] args) {
		for(int i=0;i<=10;i++) {
			System.out.println("main:"+i);
			}
		
		Test7 t=new Test7 ();
		t.setDaemon(true);
		t.start();
		

	}
	
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
		System.out.println("run:"+i);
		}
	}

}
