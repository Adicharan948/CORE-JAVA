package com.collections.List;

import java.util.ArrayList;
import java.util.List;

public class Class1Listdemo {

	public static void main(String[] args) {
		
		
		//in list we can add based on normal and then with index we can add
		List<Integer> sno=new ArrayList<>();
		//sno.add(5,15);//Exception in thread "main" java.lang.IndexOutOfBoundsException: Index: 5, Size: 0  
		//directly in first we add like this with element ion index based it cause exception like above
		sno.add(18);
		sno.add(23);
		sno.add(24);
		sno.add(56);
		sno.add(67);
		sno.add(12);
		sno.add(1,54);//index based adding
		
		
		sno.remove(4);//index based remove
		System.out.println(sno);

	}

}



//Class1Listdemo