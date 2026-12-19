package com.collections.List;

import java.util.Stack;

public class StackDemo1 {

	public static void main(String[] args) {
		
		//STACK EXTENDS VECTOR AND STACK WORKS BASED ON LIFO(last in first out)
		//StACK MEthods are push to add,pop to remove , peek to find last element ,search to find and isempty to check
		Stack<String> S=new Stack<>();
		
		S.push("JAVA");
		S.push("sql");
		S.push("J2SE");
		S.push("JEE");
		S.push("NAAA");
		S.push("JLE");
		S.push("CSS");
	
	
		System.out.println(S.peek());
		
		System.out.println(S.search("NAAA"));
		
		System.out.println(S.isEmpty());
		
		System.out.println(S.pop());
		
		System.out.println(S);
		

	}

}
