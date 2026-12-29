package com.MultiThreading;

class thread3 extends Thread{
	public void run() {
		try {
			for(int i=1;i<=5;i++){
				System.out.println("Loading");
				Thread.sleep(1000);
			}			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}

class thread4 extends Thread{
	public void run() {
		try {
			for(int i=1;i<=3;i++){
				System.out.println("please wait");
				Thread.sleep(2000);
			}			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
	

public class Test5 extends Thread {

	public static void main(String[] args) {
		
		thread3 t1=new thread3();
		t1.start();
		
		thread4 t2=new thread4();
		t2.start();

	}

}
