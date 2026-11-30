package com.oops.inheritance;

class person {
	String name = "sai baba";
	int age = 23;
}

class student extends person {
	int rollno = 123;
	int sub1 = 98;
	int sub2 = 95;
	int sub3 = 98;
	int sub4 = 100;
	int sub5 = 93;
}

class result extends student {
	int total;
	double percentage;

	void display() {
		System.out.println("student name is:" + name);
		System.out.println("Age is:" + age);
		System.out.println("Rollno is:" + rollno);
		System.out.println("Subject 1 marks:" + sub1);
		System.out.println("Subject 2 marks:" + sub2);
		System.out.println("Subject 3 marks:" + sub3);
		System.out.println("Subject 4 marks:" + sub4);
		System.out.println("Subject 5 marks:" + sub5);

		total = sub1 + sub2 + sub3 + sub4 + sub5;
		percentage = total /5.0;

		System.out.println("Toatl marks is:" + total);
		System.out.println("Percentage is:" + percentage);
	}
}

public class PraticeProblem{

	public static void main(String[] args) {
		result r = new result();
		r.display();
	}
}
