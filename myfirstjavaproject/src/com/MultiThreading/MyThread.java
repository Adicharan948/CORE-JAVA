package com.MultiThreading;

public class MyThread {
	
	void hello() {
		
		for(int i=0;i<=10;i++) {
			System.out.println("Hello:"+i);
			
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread());
		
		for(int i=0;i<10;i++) {
			System.out.println("Main:"+i);
			
		}
		
		MyThread m=new MyThread();
		m.hello();
	
		
	}

}
