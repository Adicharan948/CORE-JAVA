package com.Arrays.searching;

import java.util.Arrays;
import java.util.Scanner;

public class Binaryrearch {

	public static void main(String[] args) {

		int[] arr = { 1, 3, 5, 7, 9, 4, 8 };
		Arrays.sort(arr);
		int mid1=-1;
		int low = 0;
		int high = arr.length - 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter element to find:");
		int key = sc.nextInt();
		while(low<=high) {
			 mid1=low+(high-low)/2;
			if(key==arr[mid1]) {
				return;
				
			}else if(key<arr[mid1]) {
				high=mid1-1;
			}else {
				low=mid1+1;
			}
		}
		

	}

}
