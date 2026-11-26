package com.Arrays;

public class Assignemnt {

	public static void main(String[] args) {
		
		int arr[]= {10000,34000,37999,64567,28767,78766};
		
//		int max=arr[0];
//		int min=arr[0];
		
		int max=Integer.MIN_VALUE;
		int min=arr[0];
		int second=Integer.MIN_VALUE;
		int count=0;
		int totalbill=0;
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
				
			}else if(arr[i]>second) {
				second=arr[i];
			}
			
			if(arr[i]>30000) {
				count++;
			}
			
			totalbill+=arr[i];
		}
		System.out.println(max);
		System.out.println(min);
		System.out.println(second);
		System.out.println(count);
		System.out.println(totalbill);

	}

}
