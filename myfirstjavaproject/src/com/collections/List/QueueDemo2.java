package com.collections.List;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo2 {

	public static void main(String[] args) {

		Queue<Integer> q = new LinkedList<>();

		/// queue follows fifo first in first out
		// methods in queue
		q.offer(10);
		q.offer(30);
		q.offer(70);
		q.offer(90);
		q.offer(20);
		System.out.println(q);

		System.out.println(q.peek()); // for seeing 
//		
		System.out.println(q.poll());// for removing
	

		
		System.out.println(q);

	}

}
