package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Test2ADDALL {

	public static void main(String[] args) {
		
		Collection<String> boys=new ArrayList<>();
		boys.add("sai");//add method
		boys.add("nani");
		boys.add("varun");
		boys.add("balu");
		
		
//		boys.clear();//clear method
		System.out.println(boys);
		
		Collection<String> girls=new ArrayList<>();
		girls.add("keerthana");
		girls.add("pooji");
		girls.add("baharthi");
		girls.add("navya");
		
		
		System.out.println(girls);
		
		
		Collection<String> Students=new ArrayList<>();
		Students.addAll(boys);//addall method
		Students.addAll(girls);
		
		System.out.println(Students);
		
		
		System.out.println(Students.contains("baharthi"));//conatins method to check returns true or false
		
		Collection<String> kids=new ArrayList<>();
		
		System.out.println(Students.containsAll(boys));
		System.out.println(Students.containsAll(girls));
		
		
		
		
		

	}

}
