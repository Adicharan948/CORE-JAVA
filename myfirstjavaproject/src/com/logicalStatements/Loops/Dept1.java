package com.logicalStatements.Loops;

import java.util.Scanner;

public class Dept1 {
	private static final int bonus = 0;

	Scanner sc = new Scanner(System.in);

	static double finalsalary;

	static String dept = "IT";

	void deptname() {
		System.out.println(dept);
	}

	class Employee1 {

		static int id = 1;
		static String name = "charan";
		static double salary = 10000;

	}

	class Bonus {

		static double bonuspercentage =10;
		static double salary = 10000;
		
		static double addsalary=salary*10/100;
		static double finalsalary=salary+addsalary;
		
	}
	


	public static void main(String[] args) {

		Dept1 d = new Dept1();

		d.deptname();

		System.out.println(Employee1.id);
		System.out.println(Employee1.name);
		System.out.println(Employee1.salary);

		System.out.println("percentage of bonus is:"+Bonus.bonuspercentage);
		System.out.println(Bonus.finalsalary);

	}

}
