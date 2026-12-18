package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Test10RetainAll {

	public static void main(String[] args) {
		
		Collection<String>fruits=new ArrayList<>();
		fruits.add("mango");
		fruits.add("orange");
		fruits.add("apple");
		fruits.add("sapota");
		fruits.add("pineaapple");
		fruits.add("cucumber");
		
		System.out.println(fruits);
		Collection<String> Vegtables =new ArrayList<>();
		Vegtables.add("Tomato");
		Vegtables.add("spinach");
		Vegtables.add("carrot");
		Vegtables.add("cucumber");
		Vegtables.add("ladyfinger");
		
		
		System.out.println(Vegtables);
		
		//RetainALL only the element in this collection that are contained in specficied condition
		System.out.println(fruits.retainAll(Vegtables));;
		
		
		

	}

}
