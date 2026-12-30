package com.MultiThreading;


//thread sleep and interrupt
public class Test9 extends Thread {

	public static void main(String[] args) {
		for(int i=0;i<=10;i++) {
			System.out.println("main:"+i);
			}
		
		Test9 t=new Test9 ();
		Thread.interrupted();
		t.start();
		

	}
	
	@Override
	public void run() {
		try {
			for(int i=0;i<=10;i++) {
				System.out.println("run:"+i);
				Thread.sleep(1000);
			}
			}catch(Exception e) {
				e.printStackTrace();
		}
		
	}
	

}
