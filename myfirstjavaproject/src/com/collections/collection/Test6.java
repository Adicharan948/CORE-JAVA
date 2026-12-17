package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Test6 {

	public static void main(String[] args) {
		
		Collection<String> names=new ArrayList<>();
		names.add("sai");
		names.add("ram");
		names.add("bani");
		names.add("nani");
		names.add("vamsi");
		
		
		System.out.println(names.size());
		
		names.remove("sai");//remove that 1 in collection
		names.removeAll(names);//remove all from the collection
		System.out.println(names);

	}

}
