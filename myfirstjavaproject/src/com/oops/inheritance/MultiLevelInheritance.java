package com.oops.inheritance;


//implicity single inheritance
class BigAnimals{
	
	void sound(){
		System.out.println("Animals can talk but make sound!!");
		
	}
	
	void walk(){
		System.out.println("Animals can walk and run!!");
		
	}
	
}


//sinagle inheritance
class Dogs extends BigAnimals{
	
	void sound() {
		System.out.println("Dog can sound like bow bow!!");
	}
	
}


//multi level inheritance
class BabyDogs extends Dogs{
	
	void sound(){
		System.out.println("Babydog can sound like uff uff");
		
	}
	
}


//Driver class
public class MultiLevelInheritance {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		BabyDogs d=new BabyDogs();
		d.sound();
		d.walk();
		
		//parent calling creating new object
		Dogs d1=new Dogs();
		d1.sound();
}

}
