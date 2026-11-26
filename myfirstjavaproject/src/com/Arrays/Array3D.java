package com.Arrays;

public class Array3D {

	public static void main(String[] args) {
		
		int[][][] arr=new int[3][3][3];
		
		arr[0][0][0]=10;
		arr[1][1][1]=20;
		arr[2][2][2]=30;
		
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				for(int k=0;k<arr[i][j].length;k++) {
					System.out.print(arr[i][j][k]+" ");
					
				}
				System.out.println();
			}
			System.out.println();
		}
		System.out.println();
		
		
		for(int[][]a2:arr) {
			for(int []a1:a2) {
				for(int a:a1) {
					System.out.print(a+" ");
				}
				System.out.println();
				
			}
			System.out.println();
		}

	}

}
