package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Test4Equals {

	public static void main(String[] args) {
		
		Collection<String> c1=new ArrayList<>();
		c1.add("A");
		c1.add("B");
		
		System.out.println(c1.hashCode());
		
		Collection<String> c2=new ArrayList<>();
		c2.add("AB");

		System.out.println(c2.hashCode());
		
		Collection<String> names=new ArrayList<>();
		
		if(names.isEmpty()) {
			names.add("sai");
			names.add("ram");
			names.add("sai");
			
		}
		
		System.out.println(names);

	}

}
