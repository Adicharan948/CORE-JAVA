package com.collections.List;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


// LinkedHashMap  follows insertion order where HashMap follows HIghest value
public abstract class LinkedHashMap {

	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a String:");
		
		String Str=sc.nextLine();
		
		Map<Character,Integer>map=new java.util.LinkedHashMap<>();
		
		
		char[] ch=Str.toCharArray();
		
		for(char c:ch) {
			
			map.put(c,map.getOrDefault(c, 0)+1);
		}
		
		System.out.println(map);
		

	}

}



//.Write a Java Program to find the frequency of the characters in a string using HashMap 
//
//Input :-Hello
//
//Output:- H -> 1
//                e-> 1
//                l-> 2
//                o -> 1