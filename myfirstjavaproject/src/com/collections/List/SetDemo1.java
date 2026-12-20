package com.collections.List;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SetDemo1 {

	public static void main(String[] args) {
		
		
		//HashSet interbnally implements HashMap
		Map<Integer,String> map=new HashMap<>();
		map.put(1, "sai");
		map.put(2, "sai");
		map.put(3, "sai");
		
		System.out.println(map);
		
		
		
		//working based on hashmap  upto 12 capacity is 12 after 12 capacity is 32 then we need to do num%32
		Set<Integer> s = new HashSet<>();
		s.add(17);
		s.add(10);
		s.add(6);
		s.add(1);
		s.add(16);
		s.add(34);
		s.add(32);
		s.add(49);
		s.add(7);
		s.add(4);
		s.add(23);
		s.add(24);
		s.add(12);
		
		System.out.println(s);

	}

}
