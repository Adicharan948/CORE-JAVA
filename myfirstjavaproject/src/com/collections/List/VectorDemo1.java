package com.collections.List;

import java.util.Enumeration;
import java.util.Vector;

public class VectorDemo1 {

	public static void main(String[] args) {
		
		Vector<Integer> v=new Vector<>();
		
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		
		System.out.println(v);
		
		
		Enumeration<Integer> en=v.elements();
		
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
		
		

	}

}
