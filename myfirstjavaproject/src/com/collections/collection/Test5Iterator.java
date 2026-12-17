package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Test5Iterator {

	public static void main(String[] args) {
		
		Collection<String> names=new ArrayList<>();
		names.add("sai");
		names.add("ram");
		names.add("bani");
		names.add("nani");
		names.add("vamsi");
		
		System.out.println(names);
		
		
		// iterator
		
		for(String name:names) {
			System.out.println(name);
		}
		
		
		Iterator<String>itr=names.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		String nn=itr.next();
		if(nn.equals("bani")) {
			itr.remove();
		}

	}

}
