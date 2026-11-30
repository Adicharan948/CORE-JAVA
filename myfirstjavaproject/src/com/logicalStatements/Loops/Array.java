package com.logicalStatements.Loops;
public class Array {
	public static void main(String[] args) {
		int[]arr= {10,25,5,40,15,60,30};
		int max=arr[0];
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
				
				count=i;
				
				
			}
		}
		System.out.println(max);
		System.out.println(count);
	}
}
