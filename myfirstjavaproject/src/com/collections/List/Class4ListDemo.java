package com.collections.List;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Class4ListDemo {

	public static void main(String[] args) {

		// iterator
		List<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);

		System.out.println(numbers);

		// List iterator
		ListIterator<Integer> litr = numbers.listIterator();

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}

		System.out.println("**************************");
		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

		// sort() Method
		numbers.sort(Comparator.naturalOrder());

		System.out.println(numbers);

		numbers.sort(Comparator.reverseOrder());

		System.out.println(numbers);

	}

}
