package com.collections.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Class3Listdemo {

	public static void main(String[] args) {

		
		//iterator
		List<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		
		System.out.println(numbers);
		
		Iterator<Integer> itr=numbers.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
