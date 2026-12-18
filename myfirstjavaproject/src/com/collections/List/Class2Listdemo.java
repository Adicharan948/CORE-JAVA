package com.collections.List;

import java.util.ArrayList;
import java.util.List;

public class Class2Listdemo {

	public static void main(String[] args) {
		
		List<Integer> numbers=new ArrayList<>();
		
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(50);
		numbers.add(1,60);
		numbers.add(80);
		numbers.add(90);
		numbers.add(3,100);
		
		
		//set index based
		numbers.set(4, 120);
		
		
		//for gettinh index we use get(i);
		
		for(int i=0;i<numbers.size();i++) {
			System.out.println(numbers.get(i));
			
			
//			//numbers.set(20, 200);Exception in thread "main" java.lang.IndexOutOfBoundsException: 
//			//Index 20 out of bounds for length 8
//			
//			//numbers.remove(20);Exception in thread "main" java.lang.IndexOutOfBoundsException: 
//				//Index 20 out of bounds for length 8
//			
//			
//			//to remove based on index
//			

			
		}
		
		System.out.println(numbers);
		
		numbers.remove(numbers.indexOf(20));
		
		System.out.println(numbers);

	}

}
