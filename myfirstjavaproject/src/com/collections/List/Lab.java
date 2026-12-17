package com.collections.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lab {

	public static void main(String[] args) {
		
		
		List<Integer> List1=new ArrayList<>();
		List1.add(1);
		List1.add(3);
		List1.add(5);
		
		
		List<Integer> List2=new ArrayList<>();
		List2.add(2);
		List2.add(4);
		List2.add(6);
		
		List<Integer> List3=new ArrayList<>();
		List3.addAll(List1);
		List3.addAll(List2);
		
		System.out.println(List1);
		System.out.println(List2);
		
		Collections.sort(List3);
		
		System.out.println(List3);
		
		
		
		ArrayList<Integer> List4=new ArrayList<>(Arrays.asList(4,6,8));
		
		ArrayList<Integer> List5=new ArrayList<>(Arrays.asList(3,7,9));
		
		
		List<Integer> merged=new ArrayList<>();
		
		merged.addAll(List4);
		merged.addAll(List5);
		
		Collections.sort(merged);
		
		System.out.println(merged);
		
		
		
		

	}

}



//1.You have two sorted lists of student roll numbers. You need to merge them into one single list and sort it.
//
//Task:
//1. Create list1 = [1, 3, 5]
//2. Create list2 = [2, 4, 6]
//3. Merge both into a new ArrayList called merged
//
//4. Print the final list as sorted