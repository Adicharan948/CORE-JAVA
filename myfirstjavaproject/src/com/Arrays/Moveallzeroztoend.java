package com.Arrays;


//Write java program to moves all zero to end
//eg: arr={1,0,3,2,0,9,0,8,0,7}
//output: {1,3,2,9,7,0,0,0,0}

import java.util.Arrays;
import java.util.Scanner;

public class Moveallzeroztoend {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of array:");
		int size=sc.nextInt();
		int []arr=new int[size];
		
		System.out.println("enter the elements:");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int index=0;  // non-zero numbers kosam
		
		
		// Step 1: Non-zero numbers ni mundhu pettu
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				arr[index]=arr[i];
				index++;
			}
		}
			
			 // Step 2: Migilina places lo zeros pettu
			while(index <arr.length) {
				arr[index]=0;
				index++;
			}
			System.out.println(Arrays.toString(arr));
			
			
		}

	}


