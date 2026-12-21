package com.collections.List;

import java.util.Stack;

public class Weektest1 {

	public static void main(String[] args) {
		
		Stack<Integer> St=new  Stack<>();
		St.push(10);
		St.push(20);
		St.push(30);
		St.push(40);
		System.out.println(St.pop());
		St.push(50);
		System.out.println(St.peek());
		St.pop();
		St.push(60);
		System.out.println(St.search(20));
		System.out.println(St);
		System.out.println(St.size());

	}

}
