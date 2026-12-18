package com.collections.collection;

public class Test9object {

	public static void main(String[] args) {
		
		Object [] objs=new Object[10];
		objs[0]="ws";
		objs[1]=100;
		objs[2]=200.5f;
		objs[3]=200L;
		
		for(Object o:objs) {
			System.out.println(o);
			
		}

	}

}
