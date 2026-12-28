//1.Create a class that extends Thread.
//Create three student threads.
//Each thread should display its student name and attendance percentage.
//Execute all three threads simultaneously.



package com.MultiThreading;

public class Test1 extends Thread{
	
	String name;
	int attendance;
	
	public Test1(String name, int attendance) {
		super();
		this.name = name;
		this.attendance = attendance;
	}

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		
	Test1 t1=new Test1("sai", 98);
	Test1 t2=new Test1("name", 93);
	Test1 t3=new Test1("sairam", 78);
	t1.start();
	t2.start();
	t3.start();
		

	}

	@Override
	public void run() {
		System.out.println(name + ":"+attendance);
	}
	

}
