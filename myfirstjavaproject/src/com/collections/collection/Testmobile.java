package com.collections.collection;

import java.util.ArrayList;
import java.util.List;

public class Testmobile {

	public static void main(String[] args) {
		
		Mobile m1=new Mobile("S24", "Samsung", 120000);
		Mobile m2=new Mobile("T10", "Redmi", 18000);
		Mobile m3=new Mobile("N89", "Relame", 12000);
		Mobile m4=new Mobile("iphone15pro", "Apple", 120000);
		Mobile m5=new Mobile("15", "OnePlus", 120000);
		
		List<Mobile> m=new ArrayList<>();
		
		m.add(m5);
		m.add(m4);
		m.add(m3);
		m.add(m2);
		m.add(m1);
		
		System.out.println(m);

		
		
		
		
		
		///The method sort(List<T>) in the type Collections is not applicable for the arguments (Mobile)
//		Collections.sort(m);

	}

}
