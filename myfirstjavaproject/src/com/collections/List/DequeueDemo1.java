package com.collections.List;

import java.util.Deque;
import java.util.LinkedList;

public class DequeueDemo1 {

	/// Deque works methods like add first and last and remove first and last
	public static void main(String[] args) {
		
		Deque<Integer>q=new LinkedList<>();
		q.offerFirst(1);
		q.offerFirst(4);
		q.offerFirst(6);
		q.offerLast(9);
		
		System.out.println(q);
		
		
		System.out.println(q.removeLast());
		
		System.out.println(q.removeFirst());
		
	

	}

}
