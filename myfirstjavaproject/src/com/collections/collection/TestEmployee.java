package com.collections.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployee {

    public static void main(String[] args) {
    	
    	System.out.println("Main Method Started");
    	
    	List<Integer>list=new ArrayList<>();
    	list.add(10);
    	list.add(5);
    	list.add(7);
    	list.add(20);
    	list.add(15);
    	list.add(25);
    	
    	Collections.sort(list);
    
    	System.out.println(list);
    	
    	

        Employee1 e1 = new Employee1(1, "sai", 10000.00);
        Employee1 e2 = new Employee1(9, "nani", 20000.00);
        Employee1 e3 = new Employee1(6, "sasi", 30000.00);
        Employee1 e4 = new Employee1(4, "pavan", 5000.00);
        Employee1 e5 = new Employee1(51, "tahrun", 18000.00);

        List<Employee1> EmpList = new ArrayList<>();

        EmpList.add(e1);
        EmpList.add(e2);
        EmpList.add(e3);
        EmpList.add(e4);
        EmpList.add(e5);

        ///The method sort(List<T>) in the type Collections is not applicable for the arguments (List<Employee1>)
        Collections.sort(EmpList);
        
        
        for(Employee1 e: EmpList) {
        	System.out.println(e);
        }
    }
}