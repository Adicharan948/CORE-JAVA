package com.Arrays.searching;

import java.util.Scanner;

public class Linearserach {

	public static void main(String[] args) {
		
		int []arr= {3,21,4,5,6,8,9};
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter element to find:");
		int key=sc.nextInt();
		boolean status=false;
		
		for(int i=0;i<arr.length;i++) {
			if(key==arr[i]) {
				System.out.println("element found at index:"+i);
				status=true;
				break;
			}
		}
		if(!status) {
			System.out.println("element not found");
		}
		sc.close();

	}

}
