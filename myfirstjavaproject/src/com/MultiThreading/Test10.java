//1. Create 3 classes and make them subclasses of the Thread class.
//In each class, override the run() method to print numbers from 1 to 50, 50 to 100, and 100 to 150 respectively.
//Execute the threads one after another using the join() method.

package com.MultiThreading;

class Mythread4 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=50;i++) {
			System.out.println("t1:"+i);
		}
		
	}
}

class Mythread5 extends Thread{
	@Override
	public void run() {
		for(int i=50;i<=100;i++) {
			System.out.println("t2:"+i);
		}
		
	}
}

class Mythread6 extends Thread{
	@Override
	public void run() {
		for(int i=100;i<=150;i++) {
			System.out.println("t3:"+i);
		}
		
	}
}
public class Test10 {

	public static void main(String[] args) {
		Mythread4 m1=new Mythread4();
		Mythread5 m2=new Mythread5();
		Mythread6 m3=new Mythread6();
		
		m1.start();
		m2.start();
		m3.start();

	}

}
