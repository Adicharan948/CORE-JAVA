package com.collections.List;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo1 {

	public static void main(String[] args) {
		
		Queue<Integer> q=new LinkedList<>();
		
		///queue follows fifo first in first out
		//methods in queue
		q.add(10);
		q.add(30);
		q.add(70);
		q.add(90);
		q.add(20);
		System.out.println(q);
		
		
		System.out.println(q.element());  //like peek
		
		System.out.println(q.remove());// for removing
		
		System.out.println(q.remove());
		
		System.out.println(q);

	}

}
