package com.collections.List;

import java.util.ArrayList;
import java.util.List;

public class Class5Listdemo {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		numbers.add(70);
		numbers.add(80);

		System.out.println(numbers);
		
		
		//sublist(from to) from including and to excluding
		
		List<Integer> numberssub =numbers.subList(2, 5);
		
		System.out.println(numberssub);
		
		numberssub.add(100);
		numberssub.add(200);
		
		System.out.println(numberssub);

	}

}
