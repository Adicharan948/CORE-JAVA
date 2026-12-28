//2.Create two threads:
//Thread 1 prints even numbers from 2 to 20.
//Thread 2 prints odd numbers from 1 to 19.


package com.MultiThreading;


class thread1 extends Thread{
	
	public void run() {
		for(int i=1;i<=20;i++) {
			if(i%2==0) {
				System.out.println("even" +i);
			}
		}
	}
	
	
}

class thread2 extends Thread{
	
	public void run() {
		for(int i=1;i<=20;i++) {
			if(i%2==1) {
				System.out.println("odd:"+i);
			}
		}
	}
	
	
}
public class Test4 extends Thread{

	public static void main(String[] args) {
		
	
		thread1 t1=new thread1();
		t1.start();
		
		thread2 t2=new thread2();
		t2.start();
//		
		

	}

	
}
