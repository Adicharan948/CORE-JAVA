package com.collections.collection;

public class Employee1 implements Comparable <Employee1>  {
	
	
	private int id;
	private String name;
	private double sal;
	
	
	@Override
	public String toString() {
		return "Employee1 [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}


	public Employee1(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}


	@Override
	public int compareTo(Employee1 o) {
		if(this.sal < o.sal) {
			return -1;
		}else if(this.sal > o.sal) {
			return 1;
		}else {
		
		return 0;
	}


	}
	
	// For String
	///return this.name.compareTo(o.name);

	


	

}
