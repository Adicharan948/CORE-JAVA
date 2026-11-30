package com.oops.inheritance;

//one class consists of mutliple childerns will consider as hieraachal inheritance
class Person{
	 void eat (){
		 System.out.println("person can eat by using hands");	
	}
	 
	 void sleep() {
		 System.out.println("person can sleep atleast 8 hrs per day");
	 }
}

class Employee extends Person{
	
	void sleep() {
		System.out.println("Employees can work 18hrs per day");
		System.out.println("Sleep 6hrs per day");
	}
	
	
}

class Student extends Person{
	@Override
	void sleep() {
		System.out.println("Student can sleep atleast 6 hrs");
		System.out.println("Most students are Studios & preparing 18hr per day");
	}
	
}

//Driver Class
public class HierachicalInheritance {

	public static void main(String[] args) {
		System.out.println("main method Started");
		
		Student s=new Student();
		s.sleep();
		s.eat();

	}

}
