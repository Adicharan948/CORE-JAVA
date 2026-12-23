package com.collections.List;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo3 {

	public static void main(String[] args) {
		
		
		///priority queue working based priorityheap like min heap and max heap
		Queue<Integer> q=new PriorityQueue<>();
		
		q.offer(10);
		q.offer(40);
		q.offer(30);
		q.offer(20);
		q.offer(25);
		
		System.out.println(q);
		
		System.out.println(q.peek());
		
		System.out.println(q.remove());
		
		System.out.println(q);

	}

}
