package com.collections.List;

public class Ojbectsum {

	public static void main(String[] args) {
		
		Object [] obj= {10,20,new Object[] {10,20,30},new Object [] {40,50,50}};
		
		int sum=0;
		for(Object o:obj) {
			if(o instanceof Integer) {
				sum=sum+(Integer) o;
				
			}else if(o instanceof Object[]) {
				for(Object x:(Object[])o) {
					sum=sum+(Integer)x;
							
				}
			}
			
		
		}
		System.out.println(sum);

	}

}


//3. Given a nested Object[] array containing integers and other nested Object[] arrays, write a Java program to find the sum of Integeres in
//Object array
//Input:
//Object[] arr = {10, new Object[]{20, 90), 40, new Object[] { 50, new Object[]{60, 70}}};
