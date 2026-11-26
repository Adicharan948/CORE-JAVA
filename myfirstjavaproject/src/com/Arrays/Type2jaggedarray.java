package com.Arrays;

import java.util.Scanner;

public class Type2jaggedarray {

	public static void main(String[] args) {
		
		int[][]arr=new int[2][];
		
		arr[0]=new int[3];
		arr[1]=new int[3];
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter elements:");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int []a1:arr) {
			for(int a:a1) {
				System.out.print(a+" ");
				
			}
			System.out.println();
		}
		
sc.close();
	}

}
