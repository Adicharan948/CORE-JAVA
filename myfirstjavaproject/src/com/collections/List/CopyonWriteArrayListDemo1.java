package com.collections.List;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyonWriteArrayListDemo1 {

	public static void main(String[] args) {

		List<Integer> list = new CopyOnWriteArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

		System.out.println(list);

		Iterator<Integer> itr = list.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
			list.add(100);// Exception in thread "main" java.util.ConcurrentModificationException
//	when we Arraylist we get this
			System.out.println(list);
			

		}
	}

}
