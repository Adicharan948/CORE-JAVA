package com.collections.List;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapLab1 {

	public static void main(String[] args) {
		
		
		Map<Integer,String> map=new HashMap<>();
		
		map.put(1, "sai");
		map.put(2, "sai");
		map.put(3, "nani");
		map.put(4, "pavan");
		map.put(5, "nani");
		map.put(6, "mani");
		map.put(7, "sasi");
		map.put(8, "ram");
		
		
//		System.out.println(map);
		
		Set<Entry<Integer,String>>entries=map.entrySet();
		Set<String> uniqueValues = new HashSet<>();
		System.out.println("Duplicate Values are :");
		for (Entry<Integer, String> ente : entries) {
			String value = ente.getValue();

			if (!uniqueValues.add(value)) {
				System.out.println(value);
			}
		}
		
	
		}
		
		
		
		
		

	}



//2.Write a Java program to find duplicate values in a HashMap.