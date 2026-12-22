package com.collections.collection;

import java.util.ArrayList;
import java.util.List;

//Driver class for comparable
public class TestEmployee {

	public static void main(String[] args) {
		
		Employee1 e1=new Employee1(1, "sai", 10000.00);
		Employee1 e2=new Employee1(2, "nani", 20000.00);
		Employee1 e3=new Employee1(6, "sasi", 30000.00);
		Employee1 e4=new Employee1(4, "pavan", 5000.00);
		Employee1 e5=new Employee1(5, "tahrun", 18000.00);
		
		List<Employee1> em=new ArrayList<>();
		
		em.add(e1);
		em.add(e2);
		em.add(e3);
		em.add(e4);
		em.add(e5);
		
		for(Employee1 e:em) {
			System.out.println(e);
		}
		
		
		
		

	}

}
