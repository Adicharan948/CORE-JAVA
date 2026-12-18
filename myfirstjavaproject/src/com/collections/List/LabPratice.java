package com.collections.List;

import java.util.Stack;

public class LabPratice {

	public static void main(String[] args) {
		
		Stack<String>s=new Stack<>();
		
		//Stack is last in first out
		
		s.push("Java");
		s.push("Sql");
		s.push("Html");
		
	
		System.out.println(s);
		
		s.peek();
		s.pop();
		
		System.out.println(s);

	}

}
