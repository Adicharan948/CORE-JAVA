package com.collections.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MissingElements {

	public static void main(String[] args) {
		List<Integer> array = new ArrayList<>(Arrays.asList(1,3,5,-10,6,9,19,10));
		
		int min = Integer.MAX_VALUE; //2,147,483,647
		int max = Integer.MIN_VALUE; //-2,147,483,648
		for (int num : array) {
			if (num < min) {
				min = num;
			}
			if (num > max) {
				max = num;
			}
		}
		System.out.println("Missing numbers:");

		for (int i = min; i <= max; i++) {
			if (!array.contains(i)) {
				System.out.print(i + " ");
			}
		}
		System.out.println("Array List : ");
	}
}

//Write a Java Program to Find the Missing numbers in a given arraylist/