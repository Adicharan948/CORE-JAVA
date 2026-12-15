package com.Arrays.sorting;

import java.util.Arrays;

public class Insertionsort {

	public static void main(String[] args) {
		int []arr= {2,3,4,6,8,9,1,5};
		
		int temp;
		
		for(int i=1;i<arr.length;i++) {
			temp=arr[i];
			int j=i;
			while(j>0 && arr[j-1]>temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
			arr[j]=temp;
			
		}
		System.out.println(Arrays.toString(arr));

	}

}
