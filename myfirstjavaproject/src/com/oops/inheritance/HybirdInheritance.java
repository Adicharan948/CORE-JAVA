package com.oops.inheritance;


interface Book{
	
	
	//abstract methods
	void javaInfo();
	
}

class J2se implements Book{

	

	@Override
	public void javaInfo() {
		System.out.println("Java is simple when you partice");
		
	}
	
	void Java8Info() {
		System.out.println("Java 8 is simple");
	}
	
}


//A class extends a class and also implements interface will consider as Hybird inheritance.
class J2EE extends J2se implements Book{
	
}

public class HybirdInheritance {

	public static void main(String[] args) {
		System.out.println("Main method Stared");
		
		J2EE j=new J2EE();
		j.Java8Info();
		j.javaInfo();
		

	}

}
