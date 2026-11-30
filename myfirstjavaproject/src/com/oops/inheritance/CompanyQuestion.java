package com.oops.inheritance;


class Dept{
	 static String deptname="IT";
}
class Employye extends Dept{
	static int id=1;
	static String name="sai";
	static double salary=10000;
}
class bonus extends Employee{
	static double bonus=10;
}

public class CompanyQuestion {
	public static void main(String[] args) {
		 CompanyQuestion c=new  CompanyQuestion();
		 c.display();
	}

	private void display() {
		
		System.out.println("Deptname is:"+Dept.deptname);
		System.out.println("id num is:"+ Employye.id);
		System.out.println("name is:"+ Employye.name);
		System.out.println("salary is:"+ Employye.salary);
		System.out.println("Bonus percentage is:"+bonus.bonus);
		double finalsalary= Employye.salary*bonus.bonus/100;
		double fsalary=Employye.salary+finalsalary;
		System.out.println("final salary is:"+fsalary);
		
	}	
}
