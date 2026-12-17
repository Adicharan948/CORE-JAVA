package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Test7 {

	public static void main(String[] args) {
		
		Collection<String> names=new ArrayList<>();
		names.add("sai");
		names.add("ram");
		names.add("bani");
		names.add("nani");
		names.add("vamsi");
		
		Object [] objs=names.toArray();//for object type
		for(Object o:objs) {
			System.out.println(o);
			
		
		}
		System.out.println("************************");
		
		//String for any data type
		
		String [] Strlist=names.toArray(new String[names.size()]);
		for(String o:Strlist) {
			System.out.println(o);
		}
		
		

	}

}

// convert From collections to array....

//convert From  array  to collection  ....




