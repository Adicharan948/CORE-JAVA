package com.collections.List;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMaplab {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter as senteance:");
		
		String s=sc.nextLine();
		
		Map<Character,Integer> map=new HashMap<>();
		
		char[] ch=s.toCharArray();
		
		for(char c:ch) {
			
			map.put(c, map.getOrDefault(c,0)+1);
			
		}
		System.out.println(map);
		
		sc.close();

	}

}

//1.Write a Java program to count the frequency of each word in a sentence using HashMap.