package com.oops.inheritance;



//Diamond problem with methods
class vehicle {

	void hello() {

	}

}

class Human {

	void hello() {

	}

}

//why java does not support multiple inheritance..?
//Due to Diamond problem with methods& constructors..

//Multiple inheritance is not possible with classes, If we try to extends multiple classes will get CE.
//Syntax error on token ",", . expected
//class car extends vehicle,Human{
//	car c=new car();
//	c.hello();
//	
//}


public class MultipleInheritance {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

	}

}
